#!/usr/bin/env bash
# Compiles the book examples. No example is executed, so no API key is needed.
#
# Usage: build-examples.sh <maven|gradle|npm|python> [base-commit]
#
# When a base commit is given, only the projects changed since it are built.
set -uo pipefail

tool=$1
base=${2:-}

# Prints the root folder of each project that contains the given build file
project_roots() {
    git ls-files "$1" "**/$1" | xargs -r -n1 dirname | LC_ALL=C sort |
        awk '{ for (r in roots) if (index($0, r "/") == 1) next; roots[$0]; print }'
}

is_selected() {
    [ -z "$base" ] && return 0
    # Changes in the build itself affect every project
    ! git diff --quiet "$base" HEAD -- "$1" .github/scripts .github/workflows/build.yml
}

build_maven() {
    mvn -B -ntp -q -f "$1/pom.xml" test-compile
}

build_gradle() {
    (cd "$1" && ./gradlew --no-daemon --console=plain -q classes testClasses)
}

build_npm() {
    (
        cd "$1" || exit 1
        if [ -f package-lock.json ]; then
            npm ci --ignore-scripts --no-audit --no-fund || exit 1
        else
            npm install --ignore-scripts --no-audit --no-fund || exit 1
        fi
        git ls-files '*.js' '*.mjs' | while IFS= read -r file; do
            node --check "$file" || exit 1
        done
    )
}

case $tool in
    maven) build_file=pom.xml ;;
    gradle) build_file=settings.gradle ;;
    npm) build_file=package.json ;;
    python)
        git ls-files -z '*.py' | xargs -0 python -m compileall -q
        exit
        ;;
    *)
        echo "Unknown build tool: $tool" >&2
        exit 2
        ;;
esac

built=0
failed=()
for project in $(project_roots "$build_file"); do
    is_selected "$project" || continue
    built=$((built + 1))
    echo "::group::$project"
    "build_$tool" "$project" || failed+=("$project")
    echo "::endgroup::"
done

echo "Projects built: $built, failed: ${#failed[@]}"
for project in ${failed[@]+"${failed[@]}"}; do
    echo "::error::$project does not build"
done
[ ${#failed[@]} -eq 0 ]
