
package ma.emsi.elboudihi.tp2.tests;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;

import ma.emsi.elboudihi.tp2.tests.outil.meteo.MeteoTool;

import java.util.Scanner;

public class Test7Outils {

    public static void main(String[] args) {

        String llmKey = System.getenv("GEMINI_KEY");

        if (llmKey == null || llmKey.isBlank()) {
            System.out.println("GEMINI_KEY n'est pas definie.");
            return;
        }

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(llmKey)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.3)
                .logRequests(true)
                .logResponses(true)
                .build();

        AssistantMeteo assistant =
                AiServices.builder(AssistantMeteo.class)
                        .chatModel(model)
                        .chatMemory(
                                MessageWindowChatMemory.withMaxMessages(20)
                        )
                        .tools(new MeteoTool())
                        .build();

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== ASSISTANT METEO =====");
        System.out.println("Tapez exit pour quitter.");

        while (true) {

            System.out.print("\nVous : ");

            String question = scanner.nextLine();

            if (question.equalsIgnoreCase("exit")) {
                break;
            }

            String reponse = assistant.chat(question);

            System.out.println("Assistant : " + reponse);
        }

        scanner.close();

        System.out.println("Conversation terminee.");
    }
}
