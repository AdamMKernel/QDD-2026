# Exercice Jour 1 : Le Modèle (`Card`, `Hand`, `Player`)

## Ton objectif
À partir du fichier [CODE_CASSE_JOUR1.txt](file:///c:/Users/adamm/Documents/java%20qalite%20de%20dev/exercice/jour1_model/CODE_CASSE_JOUR1.txt), tu dois **extraire 3 classes Java propres** dans ce même dossier `exercice/jour1_model/` :
1. `Card.java`
2. `Hand.java`
3. `Player.java`

*(On suppose que `Rank` et `Suit` existent déjà dans `com.iut.cards.model`.)*

---

## Les 4 pièges à repérer et corriger

1. **Absence de package** :
   * Ajoute `package com.iut.cards.model;` (et les bons `import` si nécessaire).
2. **Violation MVC (Affichage dans le modèle)** :
   * Supprime tous les `System.out.println(...)` ! Le modèle ne doit jamais afficher quoi que ce soit.
3. **Violation de l'encapsulation & Immuabilité** :
   * Les attributs doivent être `private` (jamais `public`).
   * Dans `Card` : `rank` et `suit` ne changent jamais au cours d'une partie $\rightarrow$ mets-les `private final`.
   * Dans `Player` : `name` et `hand` ne changent pas de référence $\rightarrow$ mets-les `private final`.
   * Ajoute les constructeurs et getters propres (`getRank()`, `getSuit()`, `isFaceUp()`, `reveal()`, `hide()`, etc.).
4. **Violation SRP (Single Responsibility Principle)** :
   * `Player` ne doit pas gérer une `ArrayList` directement.
   * Crée la classe **`Hand`** qui encapsule `private final List<Card> cards;` avec `addCard(Card)`, `removeCard(Card)`, `getCards()`.
   * `Player` possède ensuite une `Hand` et délègue `addCard` / `removeCard` à sa main.

---

## Quand tu as fini
Écris tes 3 fichiers (`Card.java`, `Hand.java`, `Player.java`) dans `exercice/jour1_model/`, puis dis-moi **"corrige mon exercice"** : je te noterai et t'expliquerai chaque point !