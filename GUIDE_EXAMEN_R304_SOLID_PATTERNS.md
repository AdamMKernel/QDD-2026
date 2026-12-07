# Guide de Préparation à l'Examen R3.04 : Qualité de Développement & Design Patterns

Ce guide synthétise l'architecture exacte démontrée par votre enseignant (visible sur la photo de classe), les pièges classiques où le code est volontairement "cassé", et la méthodologie pas à pas pour réussir l'épreuve.

---

## 1. Ce que révèle la photo du cours (Le code exact du prof)

Sur la projection de l'enseignant, on observe trois éléments cruciaux :

### A. La structure des packages
L'enseignant organise le projet avec ce découpage :
* `com.iut.cards.model` : (`Card`, `Deck`, `Hand`, `Player`, `Rank`, `Suit`)
* `com.iut.cards.view` : (`CommandLineView`, `GameViewable`, plus tard `GameSwing`)
* `com.iut.cards.controller` : (`GameController`)
* `com.iut.cards.strategy` : (`GameEvaluator`, `HighCardGameEvaluator`, etc.)

### B. Les onglets ouverts chez le prof
1. `GameController.java`
2. `CommandLineView.java` (la vue console s'appelle précisément `CommandLineView`)
3. `GameViewable.java` (l'interface commune de vue)

### C. La signature du contrôleur et la méthode `run()`
```java
package com.iut.cards.controller;

import java.util.ArrayList;
import com.iut.cards.view.CommandLineView;
import com.iut.cards.model.Deck;
import com.iut.cards.model.Player;
import com.iut.cards.strategy.GameEvaluator;

public class GameController {

    CommandLineView view; // Ou GameViewable view
    GameState gameState;
    Deck deck;
    ArrayList<Player> players;
    private Player winner;
    GameEvaluator _gameEvaluator;

    public GameController(Deck deck, CommandLineView view, GameEvaluator _gameEvaluator) {
        this.deck = deck;
        this.view = view;
        view.setController(this);
        gameState = GameState.AddingPlayer;
        players = new ArrayList<>();
        this._gameEvaluator = _gameEvaluator;
    }

    public void run() {
        while (true) {
            // Boucle de jeu pilotée par l'état (Machine à états)
        }
    }
}
```

> [!IMPORTANT]
> **Différence clé avec notre code précédent :**
> 1. Le nom du package de base est `com.iut.cards` (ou `com.r304.cardgame`).
> 2. Le pattern Strategy est placé dans son propre package : **`strategy`**.
> 3. L'évaluateur est injecté dès le constructeur via `GameEvaluator _gameEvaluator`.
> 4. Il y a une méthode maîtresse **`public void run()`** avec une boucle `while (true)`.

---

## 2. Les 3 Grands Mécanismes à Maîtriser

```mermaid
flowchart TD
    subgraph Vue [VUE: CommandLineView / GameSwing]
        UI[Interface GameViewable]
    end

    subgraph Controleur [CONTROLEUR: GameController]
        SM[Machine à états : GameState]
        Loop["run() -> while(true)"]
    end

    subgraph Modele [MODELE]
        Deck[Deck & Cards]
        Players[Players & Hand]
    end

    subgraph Strategie [STRATEGY: Règle de victoire]
        Eval[Interface GameEvaluator]
        High[HighCardGameEvaluator]
        Low[LowCardGameEvaluator]
    end

    Vue -->|Appelle actions| Controleur
    Controleur -->|Notifie affichage| Vue
    Controleur -->|Met à jour| Modele
    Controleur -->|Délègue calcul gagnant| Strategie
    Eval -.->|Implémente| High
    Eval -.->|Implémente| Low
```

---

### Mécanisme 1 : La Machine à États (`GameState`)

#### À quoi ça sert ?
Empêcher les actions invalides selon le moment du jeu (ex: on ne peut pas ajouter un joueur si les cartes sont déjà distribuées).

#### Comment c'est codé ?
```java
private enum GameState {
    AddingPlayer,
    CardsDealt,
    WinnerRevealed
}
```
Dans chaque méthode du contrôleur, on teste l'état courant :
```java
public void addPlayer(String name) {
    if (gameState != GameState.AddingPlayer) {
        return; // Action refusée car mauvais état
    }
    // ... ajout du joueur
}
```

---

### Mécanisme 2 : Le Pattern Strategy (`GameEvaluator`)

#### Pourquoi le prof le demande ?
Pour respecter deux principes SOLID :
* **SRP (Single Responsibility)** : Le contrôleur orchestre le jeu, il ne calcule pas les règles mathématiques de victoire.
* **OCP (Open/Closed)** : On peut inventer 10 nouvelles règles de jeu (carte la plus haute, la plus basse, somme des cartes...) sans jamais toucher une seule ligne de `GameController`.

#### Structure du code :
1. **L'interface dans le package `strategy`** :
```java
package com.iut.cards.strategy;

import java.util.List;
import com.iut.cards.model.Player;

public interface GameEvaluator {
    Player evaluateWinner(List<Player> players);
}
```

2. **L'implémentation concrète** :
```java
package com.iut.cards.strategy;

import java.util.List;
import com.iut.cards.model.Card;
import com.iut.cards.model.Player;

public class HighCardGameEvaluator implements GameEvaluator {
    @Override
    public Player evaluateWinner(List<Player> players) {
        Player winner = null;
        Card bestCard = null;
        for (Player player : players) {
            Card card = player.getHand().getCards().get(0);
            if (bestCard == null || isBetter(card, bestCard)) {
                bestCard = card;
                winner = player;
            }
        }
        return winner;
    }

    private boolean isBetter(Card c1, Card c2) {
        if (c1.getRank().getValue() != c2.getRank().getValue()) {
            return c1.getRank().getValue() > c2.getRank().getValue();
        }
        return c1.getSuit().getValue() > c2.getSuit().getValue();
    }
}
```

---

### Mécanisme 3 : Inversion de Dépendance & Interface `GameViewable`

#### Pourquoi ?
Le contrôleur ne doit jamais savoir s'il parle à la console (`CommandLineView`) ou à une fenêtre (`GameSwing`). Il ne connaît que l'interface `GameViewable`.

```java
public interface GameViewable {
    void setController(GameController controller);
    void promptForPlayerName();
    void showPlayerName(int playerIndex, String name);
    void showFaceDownCardForPlayer(int playerIndex, String name);
    void promptForFlip();
    void showCardForPlayer(int playerIndex, String name, String rank, String suit);
    void showWinner(String winnerName);
    void promptForNewGame();
}
```

---

### Mécanisme 4 : Le Pattern Factory (Si demandé à l'examen)

Si le sujet demande une **Factory** pour créer la règle de jeu ou le deck :
```java
public class GameEvaluatorFactory {
    public static GameEvaluator createEvaluator(String type) {
        switch (type.toLowerCase()) {
            case "low":
                return new LowCardGameEvaluator();
            case "high":
            default:
                return new HighCardGameEvaluator();
        }
    }
}
```

---

## 3. Ce que le prof va "casser" à l'examen et comment le réparer

| Piège tendu par le prof | Conséquence / Symptôme | Comment le corriger le jour J |
| :--- | :--- | :--- |
| **Méthode `evaluateWinner` codée en dur dans le contrôleur** | Violation SRP / OCP | Extraire la méthode dans une classe `HighCardGameEvaluator implements GameEvaluator` et injecter l'interface dans `GameController`. |
| **Le contrôleur utilise directement `CommandLineView` au lieu de `GameViewable`** | Violation DIP (Inversion de dépendance), impossible de brancher `GameSwing` | Remplacer le type de l'attribut par `GameViewable view` dans `GameController`. |
| **Oubli de la liaison bidirectionnelle `view.setController(this)`** | `NullPointerException` quand la vue clique sur un bouton | S'assurer que le constructeur de `GameController` exécute `view.setController(this)`. |
| **Absence de vérification de l'état `gameState`** | Joueurs ajoutés en pleine partie, cartes retournées deux fois | Ajouter les `if (gameState != GameState.XXX) return;` en tête de méthode. |
| **Mauvaise visibilité des attributs (manque d'encapsulation)** | Attributs `public` modifiés de l'extérieur | Passer en `private` ou `private final` et créer les getters/setters nécessaires. |

---

## 4. Structure de projet Maven standard

Si le sujet demande un projet Maven (`pom.xml`) :
```text
mon-projet/
├── pom.xml
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── iut/
    │               └── cards/
    │                   ├── Main.java
    │                   ├── controller/
    │                   │   └── GameController.java
    │                   ├── model/
    │                   │   ├── Card.java
    │                   │   ├── Deck.java
    │                   │   ├── Hand.java
    │                   │   ├── Player.java
    │                   │   ├── Rank.java
    │                   │   └── Suit.java
    │                   ├── strategy/
    │                   │   ├── GameEvaluator.java
    │                   │   └── HighCardGameEvaluator.java
    │                   └── view/
    │                       ├── CommandLineView.java
    │                       ├── GameSwing.java
    │                       └── GameViewable.java
    └── test/
        └── java/ (Tests unitaires JUnit si demandés)
```
