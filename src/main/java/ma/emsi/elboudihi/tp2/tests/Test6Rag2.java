
package ma.emsi.elboudihi.tp2.tests;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

import java.util.Scanner;

public class Test6Rag2 {

    interface Assistant {
        String chat(String userMessage);
    }

    public static void main(String[] args) {

        String llmKey = System.getenv("GEMINI_KEY");

        if (llmKey == null) {
            System.out.println(
                    "La variable d'environnement GEMINI_KEY n'est pas définie."
            );
            return;
        }

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(llmKey)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.3)
                .build();

        // Chargement du support PDF
        String nomDocument = "langchain4j.pdf";

        Document document =
                FileSystemDocumentLoader.loadDocument(nomDocument);

        EmbeddingStore<TextSegment> embeddingStore =
                new InMemoryEmbeddingStore<>();

        // Phase 1 du RAG : ingestion du document
        System.out.println("Ingestion du document en cours...");

        EmbeddingStoreIngestor.ingest(document, embeddingStore);

        System.out.println("Ingestion terminée.");

        // Creation de l'assistant conversationnel
        Assistant assistant =
                AiServices.builder(Assistant.class)
                        .chatModel(model)
                        .chatMemory(
                                MessageWindowChatMemory.withMaxMessages(10)
                        )
                        .contentRetriever(
                                EmbeddingStoreContentRetriever.from(
                                        embeddingStore
                                )
                        )
                        .build();

        // Phase 2 : conversation avec l'assistant
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nCONVERSATION RAG");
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

        System.out.println("Conversation terminée.");
    }
}
