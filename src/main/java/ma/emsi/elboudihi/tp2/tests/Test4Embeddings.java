
package ma.emsi.elboudihi.tp2.tests;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;
import java.util.Locale;

public class Test4Embeddings {

    public static void main(String[] args) {

        String[][] phrases = {
                {
                        "J'aime jouer au football.",
                        "J'adore pratiquer le football."
                },
                {
                        "Cette voiture est rapide.",
                        "Cette voiture est lente."
                },
                {
                        "Le soleil brille aujourd'hui.",
                        "Java est un langage de programmation."
                },
                {
                        "Le médecin soigne les patients.",
                        "Le docteur traite les malades."
                },
                {
                        "Le chat dort sur le canapé.",
                        "Le chat dort sur le canapé."
                },
                {
                        "J'aime apprendre l'intelligence artificielle.",
                        "I love learning artificial intelligence."
                }
        };

        // Première partie : modèle local

        EmbeddingModel modeleLocal =
                new BgeSmallEnV15EmbeddingModel();

        System.out.println("===== MODELE LOCAL BGE =====");

        comparerPhrases(modeleLocal, phrases);


        // Deuxième partie : modèle externe Gemini

        String llmKey = System.getenv("GEMINI_KEY");

        if (llmKey == null || llmKey.isBlank()) {
            System.out.println("GEMINI_KEY n'est pas définie.");
            return;
        }

        EmbeddingModel modeleGoogle =
                GoogleGenAiEmbeddingModel.builder()
                        .apiKey(llmKey)
                        .modelName("gemini-embedding-001")
                        .taskType(
                                GoogleGenAiEmbeddingModel
                                        .TaskTypeEnum.SEMANTIC_SIMILARITY
                        )
                        .timeout(Duration.ofMillis(100))
                        .build();

        System.out.println("\n===== MODELE EXTERNE GEMINI =====");

        comparerPhrases(modeleGoogle, phrases);
    }

    private static void comparerPhrases(
            EmbeddingModel modele,
            String[][] phrases) {

        for (int i = 0; i < phrases.length; i++) {

            String phrase1 = phrases[i][0];
            String phrase2 = phrases[i][1];

            Embedding embedding1 =
                    modele.embed(phrase1).content();

            Embedding embedding2 =
                    modele.embed(phrase2).content();

            double similarite = CosineSimilarity.between(
                    embedding1,
                    embedding2
            );

            System.out.println("\nCouple " + (i + 1));
            System.out.println("Phrase 1 : " + phrase1);
            System.out.println("Phrase 2 : " + phrase2);

            System.out.printf(
                    Locale.US,
                    "Similarité : %.6f%n",
                    similarite
            );
        }
    }
}
