
package ma.emsi.elboudihi.tp2.tests;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;

public class Test3Traducteur {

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

        // Première partie : template avec un paramètre

        PromptTemplate template1 = PromptTemplate.from(
                "Traduis le texte suivant en anglais : {{texte}}"
        );

        Prompt prompt1 = template1.apply(
                Map.of("texte", "Bonjour, comment vas-tu ?")
        );

        String reponse1 = model.chat(prompt1.text());

        System.out.println("TEMPLATE AVEC UN PARAMETRE");
        System.out.println("Prompt : " + prompt1.text());
        System.out.println("Traduction : " + reponse1);

        // Deuxième partie : template avec deux paramètres

        PromptTemplate template2 = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}"
        );

        Prompt prompt2 = template2.apply(
                Map.of(
                        "langue", "espagnol",
                        "texte", "Bonjour, comment vas-tu ?"
                )
        );

        String reponse2 = model.chat(prompt2.text());

        System.out.println("\nTEMPLATE AVEC DEUX PARAMETRES");
        System.out.println("Prompt : " + prompt2.text());
        System.out.println("Traduction : " + reponse2);
    }
}
