/*
 * (C) Copyright 2026 Boni Garcia (https://bonigarcia.github.io/)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */
package io.github.bonigarcia.ce;

import java.util.stream.Collectors;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.Reasoning;
import com.openai.models.ReasoningEffort;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.ResponseCreateParams.Builder;
import com.openai.models.responses.ResponseUsage;

public class OpenAiGptBasic implements AutoCloseable {

    OpenAIClient client;
    ChatModel model;
    double temperature;
    ReasoningEffort reasoning;

    public OpenAiGptBasic(ChatModel model, ReasoningEffort reasoning,
            float temperature) {
        this.model = model;
        this.reasoning = reasoning;
        this.temperature = temperature;

        // OPENAI_API_KEY should be set as an environment variable
        client = OpenAIOkHttpClient.fromEnv();
    }

    public String queryModel(String prompt) {
        Builder modelBuilder = ResponseCreateParams.builder().model(model)
                .input(prompt)
                .reasoning(Reasoning.builder().effort(reasoning).build());
        // Sampling controls such as temperature are accepted only without
        // reasoning
        if (ReasoningEffort.NONE.equals(reasoning)) {
            modelBuilder.temperature(temperature);
        }

        long start = System.nanoTime();
        Response response = client.responses().create(modelBuilder.build());
        double latency = (System.nanoTime() - start) / 1_000_000_000.0;

        // Log some details about the response
        ResponseUsage usage = response.usage().get();
        System.out.println("\tModel: " + response.modelOrThrow().chat().get());
        System.out.printf("\tLatency: %.3f seconds%n", latency);
        System.out.println("\tInput tokens: " + usage.inputTokensOrThrow());
        System.out.println("\tOutput tokens: " + usage.outputTokensOrThrow());
        System.out.println("\tReasoning tokens: "
                + usage.outputTokensDetailsOrThrow()
                        .reasoningTokensOrThrow());
        System.out.println("\tTotal tokens: " + usage.totalTokensOrThrow());

        return response.outputOrThrow().stream()
                .filter(item -> item.message().isPresent())
                .flatMap(item -> item.message().get().contentOrThrow().stream())
                .filter(content -> content.outputText().isPresent())
                .map(content -> content.outputText().get().textOrThrow())
                .collect(Collectors.joining());
    }

    @Override
    public void close() {
        client.close();
    }

    public static void main(String[] args) {
        ChatModel model = ChatModel.of("gpt-6-luna");
        ReasoningEffort reasoning = ReasoningEffort.NONE;
        int temperature = 0;
        try (OpenAiGptBasic gpt = new OpenAiGptBasic(model, reasoning,
                temperature)) {
            String prompt = "How many tokens are in your context window?";
            System.out.println("=== Without reasoning ===");
            System.out.println("User: " + prompt);
            String response = gpt.queryModel(prompt);
            System.out.println("AI: " + response);

            gpt.reasoning = ReasoningEffort.MEDIUM;
            System.out.println("\n=== With reasoning ===");
            System.out.println("User: " + prompt);
            response = gpt.queryModel(prompt);
            System.out.println("AI: " + response);
        }
    }

}