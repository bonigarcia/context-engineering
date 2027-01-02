[![Build Status](https://github.com/bonigarcia/context-engineering/actions/workflows/build.yml/badge.svg)](https://github.com/bonigarcia/context-engineering/actions/workflows/build.yml)
[![badge-jdk](https://img.shields.io/badge/jdk-25-green.svg)](https://www.oracle.com/java/technologies/downloads/)
[![badge-python](https://img.shields.io/badge/python-3.12-green.svg)](https://www.python.org/downloads/)
[![License badge](https://img.shields.io/badge/license-Apache2-green.svg)](https://www.apache.org/licenses/LICENSE-2.0)
[![X](https://img.shields.io/badge/follow-@boni__gg-black?logo=x)](https://x.com/boni_gg)

# Context Engineering ![](https://bonigarcia.dev/img/context-engineering.png)

**Context engineering** can be defined as the practice of designing systems that provide a Large Language Model (LLM) and AI agents with all the necessary information to complete a task effectively. It goes beyond prompt engineering since it focuses on building a comprehensive and structured context from various sources like instructions, external knowledge, memory, tools, and state. The central idea is that the success of a complex LLM-based system depends more on the quality and completeness of the context provided than on the specific wording of the prompt itself.

Tobi Lütke, the CEO of Shopify, coined the term _context engineering_ in a [tweet](https://x.com/tobi/status/1935533422589399127) on June 19, 2025. He defined context engineering as _the art of providing all the context for the task to be plausibly solvable by the LLM_. This novel concept captures the essence of the current evolution of LLM-based systems, inspiring others (like me) to understand and define this emerging discipline. Since then, I've been working on a book entitled **Context Engineering: Build Consistent, Accurate, Predictable AI Systems**, published by Manning.

<a href="https://manning.com/books/context-engineering"><img src="./docs/img/context-engineering-cover.png" alt="Context Engineering" width="200"/></a>

> **v1.0.0** — This commit is the snapshot sent to the printer for the first print edition of the book. Subsequent updates will appear on the `main` branch.

This GitHub repository is intended to be a companion resource for this book and a reference for practitioners looking to understand and adopt the context engineering principles.

## Table of contents

This book aims to provide a strong, general-purpose theoretical foundation for context engineering, supported by hands-on examples. Its table of contents is the following:

1. Introduction to context engineering
2. Instructions for AI agents
3. External knowledge and retrieval
4. Tools in AI agents
5. Memory and state in agentic systems
6. User prompts for LLMs
7. Context management and orchestration
8. Evaluation and observability
9. Governance and operations
10. AI frameworks for context engineering
11. Context engineering for software development
12. The state of the art in context engineering  
Appendix A. The AI ecosystem  
Appendix B. References and further reading

Each chapter of this book begins by explaining the underlying principles and patterns of each thematic block. The final part of each chapter then presents specific examples, all of which are available in this GitHub repository. New examples will continue to be added, and existing ones maintained, even after the book is published. The goal is to provide an open-source, up-to-date reference for everyone interested in context engineering.

## Examples

This repository organizes examples by chapter to help you explore context engineering concepts in practice.

The recommended versions to run the examples are JDK 25 and Python 3.12. Most of the Java examples only need JDK 21 (the exception is the [Micronaut MCP server](./ch04/java/mcp_server/mcp-micronaut), which requires JDK 25), and most of the Python examples also support other recent versions.

#### Chapter 1. Introduction to context engineering
This chapter provides the foundations for interacting with different model providers:
- Basic interaction (OpenAI): [Python](./ch01/python/openai-gpt-basic) · [Jupyter](./ch01/jupyter/openai-gpt-basic.ipynb) · [JavaScript](./ch01/javascript/openai-gpt-basic) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/OpenAiGptBasic.java)
- Streaming (OpenAI): [Python](./ch01/python/openai-gpt-streaming) · [Jupyter](./ch01/jupyter/openai-gpt-streaming.ipynb) · [JavaScript](./ch01/javascript/openai-gpt-streaming) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/OpenAiGptStreaming.java)
- Basic interaction (Anthropic): [Python](./ch01/python/anthropic-claude-basic) · [Jupyter](./ch01/jupyter/anthropic-claude-basic.ipynb) · [JavaScript](./ch01/javascript/anthropic-claude-basic) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/AnthropicClaudeBasic.java)
- Streaming (Anthropic): [Python](./ch01/python/anthropic-claude-streaming) · [Jupyter](./ch01/jupyter/anthropic-claude-streaming.ipynb) · [JavaScript](./ch01/javascript/anthropic-claude-streaming) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/AnthropicClaudeStreaming.java)
- Basic interaction (Google): [Python](./ch01/python/google-gemini-basic) · [Jupyter](./ch01/jupyter/google-gemini-basic.ipynb) · [JavaScript](./ch01/javascript/google-gemini-basic) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/GoogleGeminiBasic.java)
- Streaming (Google): [Python](./ch01/python/google-gemini-streaming) · [Jupyter](./ch01/jupyter/google-gemini-streaming.ipynb) · [JavaScript](./ch01/javascript/google-gemini-streaming) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/GoogleGeminiStreaming.java)
- Basic interaction (Ollama): [Python](./ch01/python/ollama-local-basic) · [Jupyter](./ch01/jupyter/ollama-local-basic.ipynb) · [JavaScript](./ch01/javascript/ollama-local-basic) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/OllamaLocalBasic.java)
- Streaming (Ollama): [Python](./ch01/python/ollama-local-streaming) · [Jupyter](./ch01/jupyter/ollama-local-streaming.ipynb) · [JavaScript](./ch01/javascript/ollama-local-streaming) · [Java](./ch01/java/src/main/java/io/github/bonigarcia/ce/OllamaLocalStreaming.java)

#### Chapter 2. Instructions for AI agents
This chapter covers the definition and usage of instructions (system prompts, agent skills, instructions artifacts) as a foundation layer to shape the model behavior:
- System prompts (OpenAI): [Python](./ch02/python/openai-gpt-system-prompt) · [Jupyter](./ch02/jupyter/openai_gpt_system_prompt.ipynb) · [JavaScript](./ch02/javascript/openai-gpt-system-prompt) · [Java](./ch02/java/src/main/java/io/github/bonigarcia/ce/OpenAiGptSystemPrompt.java)
- System prompts (Anthropic): [Python](./ch02/python/anthropic-claude-system-prompt) · [Jupyter](./ch02/jupyter/anthropic_claude_system_prompt.ipynb) · [JavaScript](./ch02/javascript/anthropic-claude-system-prompt) · [Java](./ch02/java/src/main/java/io/github/bonigarcia/ce/AnthropicClaudeSystemPrompt.java)
- System prompts (Google): [Python](./ch02/python/google-gemini-system-prompt) · [Jupyter](./ch02/jupyter/google_gemini_system_prompt.ipynb) · [JavaScript](./ch02/javascript/google-gemini-system-prompt) · [Java](./ch02/java/src/main/java/io/github/bonigarcia/ce/GoogleGeminiSystemPrompt.java)
- System prompts (Ollama): [Python](./ch02/python/ollama-local-system-prompt) · [Jupyter](./ch02/jupyter/ollama_local_system_prompt.ipynb) · [JavaScript](./ch02/javascript/ollama-local-system-prompt) · [Java](./ch02/java/src/main/java/io/github/bonigarcia/ce/OllamaLocalSystemPrompt.java)
- Agent skills: [project-notetaker](./ch02/agent-skills/project-notetaker)
- Instruction artifacts: [task-tracker](./ch02/python/instruction-artifacts)

#### Chapter 3. External knowledge and retrieval
This chapter explores different patterns for providing external knowledge to a model:
- Retrieval-Augmented Generation (RAG): [OpenAI (Python)](./ch03/python/rag-openai) · [OpenAI (Jupyter)](./ch03/jupyter/rag_openai.ipynb) · [Hugging Face (Python)](./ch03/python/rag-hugging-face) · [Hugging Face (Jupyter)](./ch03/jupyter/rag_hugging_face.ipynb)
- Advanced RAG: [LangChain](./ch03/python/agentic-rag) · [Qdrant](./ch03/python/local-rag) · [PageIndex (Python)](./ch03/python/vectorless-rag-pageindex) · [PageIndex (Jupyter)](./ch03/jupyter/vectorless_rag_pageindex.ipynb) · [RAGFlow](./ch03/python/ragflow-basic)
- Context stuffing: [System prompt (Python)](./ch03/python/context-stuffing-system-prompt) · [System prompt (Jupyter)](./ch03/jupyter/context_stuffing_system_prompt.ipynb) · [User prompt (Python)](./ch03/python/context-stuffing-user-prompt) · [User prompt (Jupyter)](./ch03/jupyter/context_stuffing_user_prompt.ipynb)
- Cache-Augmented Generation (CAG): [Python](./ch03/python/cag) · [Jupyter](./ch03/jupyter/cag.ipynb)
 
#### Chapter 4. Tools in AI agents
This chapter focuses on extending the capabilities of AI agents through tools:
- Function calling: [Python](./ch04/python/function_calling) · [JavaScript](./ch04/javascript/function_calling) · [Java](./ch04/java/function_calling)
- Command-Line Interface (CLI): [workspace-analyzer](./ch04/agent-skills/workspace-analyzer)
- Model Context Protocol (MCP) server: [Python](./ch04/python/mcp_server) · [JavaScript](./ch04/javascript/mcp_server) · [Java](./ch04/java/mcp_server)

#### Chapter 5. Memory and state in agentic systems
This chapter explores how to maintain information across interactions using memory and state:
- Session memory: [Python](./ch05/python/session_memory_chat)
- Long-term memory (Mem0): [Python](./ch05/python/mem0_chat) · [JavaScript](./ch05/javascript/mem0_chat) · [Java](./ch05/java/src/main/java/io/github/bonigarcia/ce/Mem0Chat.java)
- Long-term memory (Cognee): [Python](./ch05/python/cognee_memory)
- Memory coach: [Python](./ch05/python/memory_coach)
- Session state: [Python](./ch05/python/session_state_chat) · [JavaScript](./ch05/javascript/session_state_chat) · [Java](./ch05/java/src/main/java/io/github/bonigarcia/ce/SessionStateChat.java)
- Workflow state: [Python](./ch05/python/workflow_state_handoff) · [JavaScript](./ch05/javascript/workflow_state_handoff) · [Java](./ch05/java/src/main/java/io/github/bonigarcia/ce/WorkflowStateHandoff.java)

#### Chapter 6. User prompts for LLMs
This chapter focuses on the design and optimization of user prompts, including techniques like few-shot prompting, prompt chaining, Chain-of-Thought, or ReAct:
- Few-shot prompting: [Python](./ch06/python/few-shot-ticket-normalizer) · [Jupyter](./ch06/jupyter/few-shot-ticket-normalizer.ipynb) · [JavaScript](./ch06/javascript/few-shot-ticket-normalizer) · [Java](./ch06/java/src/main/java/io/github/bonigarcia/ce/FewShotTicketNormalizer.java)
- Prompt chaining: [Python](./ch06/python/prompt-chaining-support-reply) · [Jupyter](./ch06/jupyter/prompt-chaining-support-reply.ipynb) · [JavaScript](./ch06/javascript/prompt-chaining-support-reply) · [Java](./ch06/java/src/main/java/io/github/bonigarcia/ce/PromptChainingSupportReply.java)
- Chain-of-Thought vs ReAct (DSPy): [Python](./ch06/python/dspy-cot-vs-react) · [Jupyter](./ch06/jupyter/dspy_cot_vs_react.ipynb)

#### Chapter 7. Context management and orchestration
This chapter focuses on managing and orchestrating context in complex agentic systems, including context compression, hierarchical context, or multi-agent patterns:

- Context compression: [LLMLingua](./ch07/context-compression)
- Filesystem context: [OpenViking](./ch07/openviking-filesystem)
- Collaborative agents: [CrewAI](./ch07/crewai-crew)
- Multi-agent router: [LangGraph](./ch07/multi-agent-router)
- Orchestration: [DeepAgents](./ch07/deepagents-orchestration)
- Agent-to-Agent (A2A): [Python](./ch07/a2a-example)

#### Chapter 8. Evaluation and observability
This chapter covers evaluation and observability for context-aware systems:

- Metrics: [DeepEval](./ch08/metrics-deepeval)
- Evals: [Promptfoo](./ch08/evals-promptfoo)
- LLM-as-judge: [Ragas](./ch08/llm-as-judge-ragas)
- Observability: [Langfuse](./ch08/observability-langfuse)
- Observability: [LangSmith](./ch08/observability-langsmith)

#### Chapter 9. Governance and operations
This chapter covers governance, human oversight, and operational patterns for context-aware systems:

- Personally Identifiable Information (PII) redaction: [Microsoft Presidio](./ch09/pii_presidio)
- Output validation: [Pydantic](./ch09/output_validation)
- Bias detection: [Fairlearn](./ch09/bias_detection)
- AI gateway: [LiteLLM](./ch09/litellm_gateway)
- Human-in-the-loop: [Python](./ch09/human-in-the-loop)
- Model fine-tuning: [Python](./ch09/fine_tuning)
- Context as code: [Python](./ch09/context_as_code)

#### Chapter 10. AI frameworks for context engineering
This chapter covers specific AI frameworks that facilitate context engineering, including application frameworks, agent orchestration frameworks, and AI application platforms:

- AI application frameworks: [LangChain](./ch10/langchain) · [LlamaIndex](./ch10/llamaindex) · [Haystack](./ch10/haystack) · [Spring AI](./ch10/spring_ai) · [LangChain4j](./ch10/langchain4j) · [Pydantic AI](./ch10/pydantic_ai) · [DSPy](./ch10/dspy) · [AI SDK](./ch10/ai_sdk)
- Agent orchestration frameworks: [LangGraph](./ch10/langgraph) · [CrewAI](./ch10/crewai) · [Agent Development Kit](./ch10/adk) · [Microsoft Agent Framework](./ch10/agent_framework) · [Agno](./ch10/agno) · [Embabel](./ch10/embabel) · [Parlant](./ch10/parlant) · [DeepAgents](./ch10/deepagents) · [Claude Agent SDK](./ch10/claude_agent_sdk)
- AI application platforms: [Zapier](./ch10/zapier) · [n8n](./ch10/n8n) · [OpenClaw](./ch10/openclaw) · [Temporal](./ch10/temporal) · [Amazon Bedrock AgentCore](./ch10/bedrock_agentcore) · [Gemini Enterprise Agent Platform](./ch10/gemini_agent_platform)

#### Chapter 11. Context engineering for software development
This chapter shows how context engineering supports the software development lifecycle (SDLC) through reusable skills, instruction artifacts, external documentation retrieval, orchestration layers, and specialized agents:

- Agent skills: [Claude Code](./ch11/claude-code-agent-skills)
- Instructions artifact: [Cursor rules](./ch11/karpathy-instructions-cursor)
- Documentation retrieval: [Codex with Context7](./ch11/codex-context7)
- SDLC prompt library: [SDLC prompt library](./ch11/sdlc-prompt-library)
- Specification-driven development: [Spec Kit](./ch11/spec-kit-sdd)
- Orchestration: [OpenCode Superpowers](./ch11/opencode-superpowers) · [Antigravity Open GSD](./ch11/antigravity-open-gsd) · [BMAD specialized agents](./ch11/bmad-specialized-agents)

#### Chapter 12. The state of the art in context engineering
This chapter covers mathematical foundations, open research challenges, technical innovation frontiers, domain-specific applications, and future directions:

- Technology radar: [Context engineering radar](./ch12/context_engineering_radar)
- Base knowledge: [Graphify base knowledge](./ch12/base_knowledge)

## Agent skills

The [skills](./skills) folder contains a collection of agent skills that apply the methods of each chapter (from Chapter 2 to Chapter 9) to your own agents. Each skill reviews one artifact you already have, such as an AGENTS.md file, a set of tool definitions, a RAG pipeline, or the context of an agent, and returns a report of findings linked to the book section that explains them. The skills follow the open [Agent Skills](https://agentskills.io/) format, so they work in Claude Code, Codex, Cursor, and other compatible agents, and the repository can be installed as a Claude Code or Codex plugin:

```
/plugin marketplace add bonigarcia/context-engineering
/plugin install context-engineering-skills@context-engineering
```

See the [skills README](./skills/README.md) for the full list, manual installation, and the evaluation harness, or browse the [skills catalog](https://bonigarcia.dev/context-engineering/agent-skills.html).

## Online resources

This repository includes interactive [web pages](https://bonigarcia.dev/context-engineering/) that complement the book and help you apply context engineering concepts in practice.

### 1. AI Ecosystem

🔗 https://bonigarcia.dev/context-engineering/ai-ecosystem.html

Curated collection of the AI ecosystem:

- Browse model families, agents, frameworks, and tooling in one place
- Search across the appendix snapshot by name, feature, license, or pricing

This page is a companion index for the Appendix A and is designed to stay easy to maintain as the ecosystem changes.

---

### 2. Context-Aware Prompt Builder

🔗 https://bonigarcia.dev/context-engineering/context-aware-prompt-builder.html

Design, compare, and reuse structured prompts across multiple frameworks and AI models:

- Build prompts using established frameworks (10-step, COSTAR, CRISPE, RTF, etc.)
- Switch frameworks dynamically while preserving intent
- Import/export prompts as JSON
- Measure approximate context usage for different models
- Load curated prompt samples for common SDLC roles

This tool is especially useful for creating and iterating on prompts in a structured, repeatable way.

---

### 3. SDLC Prompt Library

🔗 https://bonigarcia.dev/context-engineering/sdlc_prompt_library.html

Browse a curated library of prompts organized around the software development lifecycle (SDLC), including roles for architect, developer, debugger, reviewer, refactorer, tester, and documenter:

- Explore prompts visually using a card-based interface
- Filter by framework (10-step, COSTAR, CRISPE, RTF)
- Inspect full structured prompts for each role
- Copy prompts directly for reuse or adaptation

This tool is designed as a reference library, helping you understand how structured prompts vary across roles and frameworks.

---

### 4. Context Engineering Radar

🔗 https://bonigarcia.dev/context-engineering/context-engineering-radar.html

An interactive dashboard to explore and track concepts, sources, frameworks, and publications in the field of context engineering:

- Circular radar visualization using SVG geometry and polar coordinates mapping
- Classify resources across Primary, Secondary, and Tertiary ring levels
- Group items in distinct quadrants: Literature, Frameworks, Models, and Communities
- Dynamic searching, category filters, and detailed description modal overlays

---

### 5. Further Reading

🔗 https://bonigarcia.dev/context-engineering/references.html

Searchable catalog of articles, books, repositories, tutorials, and other references related to context engineering, prompting, agents, and AI engineering: context engineering, AI agents, machine learning, prompt engineering, RAG, generative AI, MCP, AI-assisted development, LLMs, memory, retrieval, multi-agent systems.

---

### 6. Agent Skills

🔗 https://bonigarcia.dev/context-engineering/agent-skills.html

Catalog of installable agent skills that apply the methods of the book to your own agents:

- Browse nine skills, from Chapter 2 (instructions and skills) to Chapter 9 (governance)
- See what each skill reviews and what it returns
- Copy the commands to install all skills as a plugin or a single skill by hand
- Search by name, chapter, or the kind of artifact a skill reviews

The data of this page is generated from the skills in the [skills](./skills) folder.

## Contributing

If you think something should be improved or want to contribute to this repo, please open a [pull request](https://github.com/bonigarcia/context-engineering/pulls). Any comments or feedback are welcome.

## About

context-engineering (Copyright &copy; 2025-2027) is an open-source project created and maintained by [Boni Garcia](https://bonigarcia.dev/), licensed under the terms of [Apache 2.0 License](https://www.apache.org/licenses/LICENSE-2.0).
