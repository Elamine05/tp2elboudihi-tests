# IA.md — Utilisation de l'intelligence artificielle

**TP2 : Utilisation de LangChain4j**

**Étudiant :** ELBOUDIHI Mohamed Elamine

**Outil utilisé :** ChatGPT (OpenAI)

## Introduction

J'ai utilisé ChatGPT comme outil d'accompagnement pendant la réalisation de ce TP, notamment pour comprendre les consignes, obtenir des propositions de prompts, résoudre les problèmes techniques rencontrés et analyser les résultats des expérimentations.

## 1. Configuration du projet Maven

J'ai utilisé ChatGPT pour :

- Configurer le projet Maven avec Java 25.
- Comprendre l'utilisation du BOM de LangChain4j.
- Identifier les dépendances nécessaires aux différents tests.
- Configurer l'accès à Gemini avec la variable d'environnement `GEMINI_KEY`.

## 2. Communication avec le LLM et calcul des coûts

J'ai demandé des explications et des propositions de code concernant :

- La configuration de `GoogleGenAiChatModel`.
- L'envoi de questions au LLM.
- L'absence de mémoire entre des requêtes indépendantes.
- La récupération des informations de consommation de tokens.
- Le calcul du coût d'une requête et du nombre de requêtes correspondant à un dollar.

## 3. Utilisation des PromptTemplate

ChatGPT m'a aidé à comprendre les classes `PromptTemplate` et `Prompt`, ainsi que la construction de modèles de prompts comportant un ou plusieurs paramètres.

## 4. Comparaison des modèles d'embeddings

J'ai utilisé ChatGPT pour proposer différents couples de phrases permettant de comparer les modèles d'embeddings BGE et Gemini.

J'ai également demandé de l'aide pour résoudre un problème de timeout rencontré avec le modèle Gemini et pour interpréter les résultats de similarité cosinus, notamment dans les cas de synonymes, d'antonymes et de phrases exprimées dans des langues différentes.

## 5. Mise en place du RAG

ChatGPT m'a accompagné dans :

- La configuration de la dépendance Easy RAG.
- La mise en commentaire du modèle local BGE utilisé précédemment.
- L'adaptation du code pour charger un fichier texte et un document PDF.
- La compréhension des phases d'ingestion et de recherche documentaire.
- La proposition de questions permettant de tester les réponses du RAG.

## 6. Utilisation des outils

J'ai demandé de l'aide pour intégrer les méthodes météo et de géolocalisation fournies dans l'énoncé du TP.

ChatGPT m'a également aidé à comprendre les annotations `@Tool` et `@P`, à configurer le service IA et à proposer différents scénarios de test.

## 7. Logging et analyse des échanges

J'ai utilisé ChatGPT pour configurer Logback, activer l'affichage des requêtes et des réponses, puis analyser les échanges réellement obtenus dans la console lors de l'utilisation successive des deux outils.

J'ai également demandé des explications sur la possibilité de réduire la consommation de tokens en regroupant la géolocalisation et la consultation des prévisions météorologiques dans un seul outil.

## Conclusion

L'intelligence artificielle m'a servi d'outil d'assistance à la compréhension, au développement, au débogage et à l'analyse des résultats. Les programmes ont été exécutés dans mon environnement local et les résultats des expérimentations ont été récupérés depuis la console IntelliJ IDEA.
