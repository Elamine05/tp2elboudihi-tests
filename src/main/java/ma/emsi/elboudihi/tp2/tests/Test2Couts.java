
package ma.emsi.elboudihi.tp2.tests;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.output.TokenUsage;

import java.util.Locale;

public class Test2Couts {

    public static void main(String[] args) {

        String llmKey = System.getenv("GEMINI_KEY");

        if (llmKey == null || llmKey.isBlank()) {
            System.out.println("GEMINI_KEY n'est pas définie.");
            return;
        }

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(llmKey)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        String question = "Quelle est la capitale du Maroc ?";
        //String question = "Je dois partir dans 2 jours à Paris ; j'y resterai 3 jours. Est-ce que je dois mettre un parapluie dans mes valises ?";

        ChatResponse response = model.chat(
                UserMessage.from(question)
        );

        TokenUsage tokenUsage = response.tokenUsage();

        int inputTokens = tokenUsage.inputTokenCount();
        int outputTokens = tokenUsage.outputTokenCount();

        // Tarifs pour un million de tokens
        double prixEntree = 0.30;
        double prixSortie = 2.50;

        // Calcul des coûts en dollars
        double coutEntree = inputTokens * prixEntree / 1_000_000;
        double coutSortie = outputTokens * prixSortie / 1_000_000;

        double coutTotal = coutEntree + coutSortie;

        double nombreRequetes = 1.0 / coutTotal;

        System.out.println("TEST 2 : COUT EN TOKENS");

        System.out.println("Question : " + question);
        System.out.println("Réponse : " + response.aiMessage().text());

        System.out.println("\nUTILISATION DES TOKENS");
        System.out.println("Tokens en entrée : " + inputTokens);
        System.out.println("Tokens en sortie : " + outputTokens);
        System.out.println("Total : " + tokenUsage.totalTokenCount());

        System.out.println("\n COUTS");

        System.out.printf(Locale.US,
                "Coût en entrée : %.8f $%n", coutEntree);

        System.out.printf(Locale.US,
                "Coût en sortie : %.8f $%n", coutSortie);

        System.out.printf(Locale.US,
                "Coût total : %.8f $%n", coutTotal);

        System.out.printf(Locale.US,
                "Nombre de requêtes pour 1 dollar : %.0f%n",
                Math.ceil(nombreRequetes));
    }
}
