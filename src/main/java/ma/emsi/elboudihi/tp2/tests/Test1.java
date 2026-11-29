
package ma.emsi.elboudihi.tp2.tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

public class Test1 {

    public static void main(String[] args) {

        String llmKey = System.getenv("GEMINI_KEY");

        if (llmKey == null || llmKey.isBlank()) {
            System.out.println(
                    "La variable d'environnement GEMINI_KEY n'est pas définie."
            );
            return;
        }

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(llmKey)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        // Test 1 : Question simple
        System.out.println("===== QUESTION SIMPLE =====");

        String question1 = "Quelle est la capitale du Maroc ?";
        //String question1 = "Comment s'appelle le chat de Pierre ?";
        String reponse1 = model.chat(question1);

        System.out.println("Question : " + question1);
        System.out.println("Réponse : " + reponse1);

        // Test 2 : Informations en temps réel
        System.out.println("\n===== HEURE ACTUELLE =====");

        String question2 = "Quelle heure est-il ?";
        String reponse2 = model.chat(question2);

        System.out.println("Question : " + question2);
        System.out.println("Réponse : " + reponse2);

        // Test 3 : Mémoire conversationnelle
        System.out.println("\n===== TEST DE MEMOIRE =====");

        String question3 =
                "Bonjour, je m'appelle Mohamed El Amine Elboudihi.";

        String reponse3 = model.chat(question3);

        System.out.println("Question : " + question3);
        System.out.println("Réponse : " + reponse3);

        String question4 = "Quel est mon nom ?";
        String reponse4 = model.chat(question4);

        System.out.println("Question : " + question4);
        System.out.println("Réponse : " + reponse4);
    }
}
