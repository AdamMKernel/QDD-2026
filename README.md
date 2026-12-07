# Jeu de Cartes — Architecture MVC, SOLID & Design Patterns (`com.iut.cards`)

Ce document présente l'architecture complète du dossier `src/` ainsi que le rôle de chaque package et de chaque fichier pour une révision finale.

---

## 1. Vue d'ensemble de l'architecture (`src/`)

```text
src/
├── main/java/com/iut/cards/
│   ├── App.java
│   ├── builder/
│   │   ├── Game.java
│   │   ├── GameBuilder.java
│   │   ├── HighCardNormalDeck.java
│   │   ├── HighCardSmallDeck.java
│   │   ├── LowCardNormalDeck.java
│   │   └── LowCardSmallDeck.java
│   ├── controller/
│   │   ├── GameController.java
│   │   └── GameState.java
│   ├── factory/
│   │   ├── DeckFactory.java
│   │   ├── DeckType.java
│   │   ├── EvaluateFactory.java
│   │   └── EvaluatorType.java
│   ├── model/
│   │   ├── Card.java
│   │   ├── Deck.java
│   │   ├── Hand.java
│   │   ├── NormalDeck.java
│   │   ├── Player.java
│   │   ├── Rank.java
│   │   ├── SmallDeck.java
│   │   ├── Suit.java
│   │   └── TestDeck.java
│   ├── strategy/
│   │   ├── GameEvaluator.java
│   │   ├── HighCardGameEvaluator.java
│   │   └── LowCardGameEvaluator.java
│   └── view/
│       ├── CommandLineView.java
│       ├── GameSwing.java
│       ├── GameViewable.java
│       └── GameViewables.java
└── test/java/com/iut/cards/
    └── GameTest.java
```

```mermaid
flowchart LR
    App["App.java (Point d'entrée)"] --> Builder["builder/ (Assemble Game)"]
    Builder --> Factory["factory/ (Crée Deck & Evaluator)"]
    App --> View["view/ (GameViewable / GameSwing)"]
    App --> Ctrl["controller/ (GameController + GameState)"]
    Ctrl --> Model["model/ (Deck, Player, Hand, Card)"]
    Ctrl --> Strategy["strategy/ (GameEvaluator)"]
    Ctrl --> View
```

---

## 2. Rôle détaillé de chaque package et fichier

### Racine : `com.iut.cards`
* **`App.java`** : Point d'entrée (`main`). Crée la vue (`GameSwing`), assemble la partie via un Builder (`HighCardSmallDeck`), instancie le `GameController(game, gs)` et démarre la machine à états avec `gc.runOneStep()`.

---

### `model/` — Données métier pures (aucun affichage)
Contient les objets du domaine. Ne dépend ni des vues, ni du contrôleur.
* **`Rank.java`** : Enum des valeurs de cartes (`TWO(2)` à `ACE(14)`).
* **`Suit.java`** : Enum des couleurs (`CARREAU(1)`, `COEUR(2)`, `PIQUE(3)`, `TREFLE(4)`).
* **`Card.java`** : Représente une carte immuable sur son rang et sa couleur (`private final Rank`, `private final Suit`), avec un état visible/caché (`reveal()`, `hide()`, `isFaceUp()`).
* **`Hand.java`** : Encapsule la liste des cartes d'un joueur (`addCard`, `removeCard`, `getCards`) — respecte **SRP**.
* **`Player.java`** : Représente un joueur (`name` et sa `Hand`), délègue l'ajout/retrait de cartes à `Hand`.
* **`Deck.java`** : Classe de base d'un paquet de cartes (`shuffle()`, `drawCard()`, `addCard()`, `getCards()`).
* **`NormalDeck.java`** : Sous-classe de `Deck` contenant les **52 cartes** (du 2 à l'As).
* **`SmallDeck.java`** : Sous-classe de `Deck` contenant les **32 cartes** (du 7 à l'As).
* **`TestDeck.java`** : Sous-classe de `Deck` contenant un petit paquet fixe pour les tests.

---

### `strategy/` — Pattern Strategy (**SRP** & **Open/Closed**)
Permet de changer la règle de victoire sans modifier le contrôleur.
* **`GameEvaluator.java`** : Interface définissant `Player evaluateWinner(List<Player> players)`.
* **`HighCardGameEvaluator.java`** : Règle où la carte la plus haute (puis la couleur la plus forte) gagne.
* **`LowCardGameEvaluator.java`** : Règle où la carte la plus basse (puis la couleur la plus faible) gagne.

---

### `factory/` — Pattern Factory
Centralise l'instanciation des paquets et des stratégies pour éviter les `new` dispersés dans le code.
* **`DeckType.java`** : Enum des types de paquets (`Normal`, `Small`, `Test`).
* **`DeckFactory.java`** : Méthode statique `makeDeck(DeckType type)` retournant `NormalDeck`, `SmallDeck` ou `TestDeck`.
* **`EvaluatorType.java`** : Enum des types de règles (`High`, `Low`).
* **`EvaluateFactory.java`** : Méthode statique `makeEvaluator(EvaluatorType type)` retournant `HighCardGameEvaluator` ou `LowCardGameEvaluator`.

---

### `builder/` — Pattern Builder
Assemble un objet `Game` complet (paquet + règle d'évaluation) prêt à l'emploi.
* **`Game.java`** : Regroupe un `GameEvaluator ge` et un `Deck deck`.
* **`GameBuilder.java`** : Interface exposant `Game getGame()`.
* **`HighCardNormalDeck.java`** : Construit une partie *Plus haute carte* avec un paquet de 52 cartes.
* **`HighCardSmallDeck.java`** : Construit une partie *Plus haute carte* avec un paquet de 32 cartes.
* **`LowCardNormalDeck.java`** : Construit une partie *Plus basse carte* avec un paquet de 52 cartes.
* **`LowCardSmallDeck.java`** : Construit une partie *Plus basse carte* avec un paquet de 32 cartes.

---

### `view/` — Pattern Composite & Inversion de Dépendance (**DIP** & **ISP**)
Gère l'affichage et les interactions utilisateur sans aucune logique métier.
* **`GameViewable.java`** : Interface que le contrôleur connaît (découple le contrôleur des vues concrètes).
* **`GameViewables.java`** : Implémente `GameViewable` (**Pattern Composite**) pour piloter plusieurs vues simultanément (`addGameViewable(GameViewable gv)`).
* **`CommandLineView.java`** : Vue en ligne de commande (terminal avec `Scanner keyboard`).
* **`GameSwing.java`** : Vue graphique Swing (`JFrame`) avec les boutons *Add View*, *Add A Player*, *Deal Cards*, *Find Winner*.

---

### `controller/` — Orchestration & Machine à États (**State**)
Fait le lien entre le modèle, la stratégie et les vues.
* **`GameState.java`** : Enum des états possibles du jeu (`AddingPlayer`, `CardsDealt`, `WinnerRevealed`).
* **`GameController.java`** :
  * Reçoit `Game` et `GameViewable` par injection de dépendances.
  * Gère le composite `GameViewables` et l'ajout dynamique de vues via `addView(GameViewable newView)`.
  * Exécute l'étape courante via `runOneStep()`.
  * Protège chaque action (`addPlayer`, `startGame`, `flipCards`) selon `gameState`.
  * Délègue le calcul du gagnant à `_gameEvaluator.evaluateWinner(players)`.

---

### `test/` — Vérification automatisée
* **`GameTest.java`** : Tests de bout en bout vérifiant les Factories (`Normal` = 52 cartes, `Small` = 32 cartes), les Stratégies (`High` / `Low`), les Builders, et les transitions d'états du `GameController`.

---

## 3. Commandes rapides (Compilation, Exécution, Tests)

### Compiler le projet et les tests
```powershell
javac -d target/classes -sourcepath src/main/java src/main/java/com/iut/cards/App.java src/main/java/com/iut/cards/view/CommandLineView.java
javac -d target/test-classes -cp target/classes src/test/java/com/iut/cards/GameTest.java
```

### Lancer l'application (Interface Swing)
```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.12.101-hotspot\bin\java.exe" -cp target/classes com.iut.cards.App
```

### Lancer les tests (`GameTest`)
```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.12.101-hotspot\bin\java.exe" -ea -cp "target/classes;target/test-classes" com.iut.cards.GameTest
```
