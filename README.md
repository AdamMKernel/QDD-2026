# Guide de Révision Examen — `com.iut.cards` (Qualité de Développement)

Ce document résume l'architecture du projet, les **Design Patterns** utilisés (pour les **questions de cours**) et les **recettes pratiques** pour modifier ou étendre le code rapidement (pour les **questions de TP**).

---

## 1. Architecture Générale : MVC + Machine à États

Le projet suit le patron **MVC (Model – View – Controller)** :

- **Model (`com.iut.cards.model`)** : contient uniquement les données et règles métier de base (`PlayingCard`, `Rank`, `Suit`, `Hand`, `Player`, `Deck` et ses sous-classes `NormalDeck`, `SmallDeck`, `TestDeck`). **Aucune dépendance vers la vue ou le contrôleur.**
- **View (`com.iut.cards.view`)** : gère l'affichage et les saisies utilisateur via l'interface `GameViewable` (`CommandLineView`, `GameSwing`, et le composite `GameViewables`).
- **Controller (`com.iut.cards.controller`)** : `GameController` orchestre le déroulement d'une partie selon l'état `GameState` :
  1. `AddingPlayer` → demande les noms de joueurs (`promptForPlayerName()`)
  2. `CardsDealt` → distribue les cartes face cachée (`startGame()`), puis demande de retourner (`promptForFlip()`)
  3. `WinnerRevealed` → retourne les cartes, évalue le gagnant (`_gameEvaluator.evaluateWinner(players)`), affiche le gagnant, remet les cartes dans le deck (`rebuildDeck()`), puis propose une nouvelle partie (`promptForNewGame()`).

```text
App ──▶ GameBuilder ──▶ Game (GameEvaluator + Deck)
 │
 ▼
GameController ◀──▶ GameViewable (GameViewables [Composite])
 │                        ├── GameSwing
 │                        └── CommandLineView
 ▼
Deck / Player / Hand / PlayingCard
```

### Succession complète d'exécution (de `App.main` à la fin d'une manche)

Voici l'ordre exact des appels qui font tourner le programme :

1. **Initialisation (`App.main`)**
   - Crée la vue (`GameSwing gs = new GameSwing(); gs.createAndShowGUI();`).
   - Construit le jeu via un Builder (`Game game = new HighCardSmallDeck().getGame();`), qui appelle `EvaluateFactory` + `DeckFactory`.
   - Crée le contrôleur (`GameController gc = new GameController(game, gs);`) :
     - Récupère `deck` et `_gameEvaluator` depuis `game`.
     - Initialise `gameState = GameState.AddingPlayer`.
     - Enregistre la vue dans `gameViewables` (`addView(gs)` → `gs.setController(this)` → `runOneStep()`).
   - Appelle `gc.runOneStep()` → comme l'état est `AddingPlayer`, la vue exécute `promptForPlayerName()`.

2. **Phase 1 — Ajout des joueurs (`GameState.AddingPlayer`)**
   - La vue récupère un nom saisi et appelle `gc.addPlayer(name)`.
   - `GameController` crée `new Player(name)`, l'ajoute à `players`, puis notifie toutes les vues via `gameViewables.showPlayerName(index, name)`.
   - Rappelle `runOneStep()` → redemande un joueur tant qu'on ne lance pas la partie.

3. **Phase 2 — Lancement & Distribution (`gc.startGame()` → `GameState.CardsDealt`)**
   - La vue déclenche `gc.startGame()`.
   - `deck.shuffle()` mélange le paquet.
   - Pour chaque joueur `p` dans `players` :
     - `p.addCard(deck.removeTopCard())` donne la carte du dessus au joueur.
     - `gameViewables.showFaceDownCardForPlayer(index, p.getName())` affiche la carte face cachée.
   - Passe `gameState = GameState.CardsDealt`.
   - Rappelle `runOneStep()` → la vue exécute `promptForFlip()`.

4. **Phase 3 — Révélation & Évaluation (`gc.flipCard()` → `GameState.WinnerRevealed`)**
   - La vue déclenche `gc.flipCard()`.
   - Pour chaque joueur `p` :
     - `p.getCard(0).flip()` retourne la carte.
     - `gameViewables.showCardForPlayer(index, name, rank, suit)` affiche la carte aux vues.
   - `_gameEvaluatorWinner()` appelle `_gameEvaluator.evaluateWinner(players)` (Strategy) pour trouver `winner`.
   - `displayWinner()` appelle `gameViewables.showWinner(winner.getName())`.
   - `rebuildDeck()` remet la carte de chaque joueur dans le `deck` (`deck.returnCardToDeck(player.removeCard())`).
   - Passe `gameState = GameState.WinnerRevealed`.
   - Rappelle `runOneStep()` → la vue exécute `promptForNewGame()`.

5. **Manche suivante**
   - Si l'utilisateur relance une partie, la vue rappelle `gc.startGame()`, et le cycle reprend à l'étape 3 avec le deck reconstitué.

```text
[AddingPlayer] ──(addPlayer)──▶ [AddingPlayer]
      │
  (startGame: shuffle + deal)
      ▼
 [CardsDealt]  ──(flipCard: flip + evaluateWinner + showWinner + rebuildDeck)──▶ [WinnerRevealed]
      ▲                                                                                  │
      └──────────────────────────(startGame: nouvelle manche)────────────────────────────┘
```

---

## 2. Fiche Questions de Cours — Les Design Patterns du Projet

### A. Strategy (`strategy/`)
- **Définition** : encapsule une famille d'algorithmes interchangeables derrière une interface commune pour pouvoir changer de comportement à l'exécution sans modifier le code client.
- **Dans le projet** :
  - Interface : `GameEvaluator` (`evaluateWinner(ArrayList<Player> players)`)
  - Stratégies concrètes : `HighCardGameEvaluator` (carte la plus forte), `LowCardGameEvaluator` (carte la plus faible).
  - Client : `GameController` utilise `GameEvaluator` sans savoir quelle règle est appliquée.
- **Principe SOLID lié** : **Open/Closed Principle (OCP)** — on peut ajouter une nouvelle règle sans modifier `GameController`.

### B. Factory (Simple Factory) (`factory/`)
- **Définition** : centralise et encapsule la logique d'instanciation d'objets dans une méthode dédiée, en masquant les classes concrètes au code appelant.
- **Dans le projet** :
  - `DeckFactory.makeDeck(DeckType)` → retourne un `Deck` (`NormalDeck`, `SmallDeck`, `TestDeck`).
  - `EvaluateFactory.makeEvaluator(EvaluatorType)` → retourne un `GameEvaluator` (`HighCardGameEvaluator`, `LowCardGameEvaluator`).
- **Avantage** : évite de disperser des `new NormalDeck()` ou des `switch` partout dans l'application.

### C. Builder (`builder/`)
- **Définition** : sépare la construction d'un objet complexe de sa représentation, en assemblant ses composants étape par étape ou selon des configurations prédéfinies.
- **Dans le projet** :
  - Produit final : `Game` (contient un `GameEvaluator` + un `Deck`).
  - Interface Builder : `GameBuilder` (`getGame()`).
  - Builders concrets : `HighCardNormalDeck`, `HighCardSmallDeck`, `LowCardNormalDeck`, `LowCardSmallDeck`.
- **Différence Factory vs Builder (question classique)** :
  - **Factory** crée **un seul objet** d'une famille (un `Deck` ou un `GameEvaluator`) en un appel.
  - **Builder** **assemble plusieurs objets/étapes** pour construire un objet composite (`Game` = `Deck` + `GameEvaluator`).

### D. Composite (`view/GameViewables.java`)
- **Définition** : permet de traiter un **groupe d'objets** de la même manière qu'un **objet unique** en implémentant la même interface.
- **Dans le projet** :
  - `GameViewables` implémente `GameViewable` et contient une `ArrayList<GameViewable>`.
  - Quand `GameController` appelle `gameViewables.showWinner(...)`, `GameViewables` propage l'appel à toutes les vues enregistrées (ex. Swing + Console + vue de test simultanément).

### E. Adapter (`view/GameViewable.java`)
- **Définition** : convertit l'interface d'une classe existante (ou tierce) en une autre interface attendue par le client, sans modifier la classe d'origine.
- **Dans le projet** :
  - `GameController` ne connaît que `GameViewable`.
  - `GameSwing` ou `CommandLineView` implémentent `GameViewable` pour adapter l'affichage Swing / Console au contrat du contrôleur.
  - Si on reçoit une classe tierce incompatible (ex. `LegacyUI` avec `afficher(String)`), on crée un `LegacyUIAdapter implements GameViewable` qui traduit les appels.

### F. Principes de Qualité (Questions fréquentes)
- **Faible couplage** : `GameController` dépend d'interfaces (`GameViewable`, `GameEvaluator`) et d'une abstraction (`Deck`), pas des classes concrètes.
- **Forte cohésion** : chaque package a une responsabilité unique (`model`, `view`, `controller`, `strategy`, `factory`, `builder`).
- **Injection de dépendances** : `GameController(Game game, GameViewable view)` reçoit ses dépendances via le constructeur au lieu de les instancier lui-même → facilite les tests unitaires.

---

## 3. Fiche Questions de TP — Recettes Rapides (Copier-Coller)

### Recette 1 : Ajouter une nouvelle règle de jeu (ex. `SuitPriorityEvaluator`)
1. **Créer la stratégie** dans `com.iut.cards.strategy` :
   ```java
   public class CustomEvaluator implements GameEvaluator {
       @Override
       public Player evaluateWinner(ArrayList<Player> players) {
           // Logique de comparaison sur player.getCard(0)
           return bestPlayer;
       }
   }
   ```
2. **Ajouter la valeur** dans `EvaluatorType.java` (ex. `Custom`).
3. **Ajouter le `case`** dans `EvaluateFactory.makeEvaluator(...)`.
4. *(Optionnel)* **Créer un Builder** dans `com.iut.cards.builder` implémentant `GameBuilder` et retournant `new Game(EvaluateFactory.makeEvaluator(...), DeckFactory.makeDeck(...))`.
5. **Mettre à jour `App.java`** pour utiliser ce nouveau builder.

---

### Recette 2 : Ajouter un nouveau type de paquet (ex. `MiniDeck`)
1. **Créer la classe** dans `com.iut.cards.model` qui hérite de `Deck` (`extends Deck`) et remplit `this.deck = new ArrayList<>()` dans son constructeur.
2. **Ajouter la valeur** dans `DeckType.java` (ex. `MiniDeck`).
3. **Ajouter le `case`** dans `DeckFactory.makeDeck(...)`.

---

### Recette 3 : Brancher une vue incompatible (Pattern Adapter)
Si le sujet donne une classe existante (ex. `ExternalDisplay` avec `printMessage(String msg)`) qu'on n'a pas le droit de modifier :
```java
public class ExternalDisplayAdapter implements GameViewable {
    private final ExternalDisplay display;
    private GameController controller;

    public ExternalDisplayAdapter(ExternalDisplay display) {
        this.display = display;
    }

    @Override
    public void setController(GameController gc) { this.controller = gc; }

    @Override
    public void showWinner(String name) { display.printMessage("Gagnant : " + name); }

    // Implémenter les autres méthodes de GameViewable en déléguant à display...
}
```
Puis l'ajouter au contrôleur avec `controller.addView(new ExternalDisplayAdapter(display))` (fonctionne grâce au Composite `GameViewables`).

---

### Recette 4 : Écrire un test unitaire sans interface graphique
Comme dans `GameTest.java`, créer un **Stub/Mock** qui implémente `GameViewable` :
- Enregistrer les valeurs reçues (`lastWinner`, `faceDownShown`, etc.) dans des attributs.
- Passer cette fausse vue à `new GameController(game, testView)`.
- Appeler `addPlayer(...)`, `startGame()`, `flipCard()` et vérifier avec `assert` (ou JUnit `assertEquals`) l'état `controller.getGameState()` et les valeurs capturées par la vue.

---

### Recette 5 : Gérer plusieurs cartes par joueur (évolution du contrôleur)
Actuellement, `GameController` suppose **1 carte par joueur** :
- `startGame()` : appelle `p.addCard(deck.removeTopCard())` une seule fois.
- `flipCard()` : lit `p.getCard(0)`.
- `rebuildDeck()` : appelle `player.removeCard()` une seule fois.

Si on passe à $N$ cartes par joueur, il faut :
1. Boucler $N$ fois dans `startGame()` pour distribuer.
2. Boucler sur `p.getHand()` dans `flipCard()` et `rebuildDeck()`.
3. Adapter `GameEvaluator` pour évaluer toute la main (`player.getHand()`) et pas seulement `player.getCard(0)`.

---

## 4. Checklist Express avant de rendre le TP
- [ ] Ai-je programmé contre les **interfaces** (`GameEvaluator`, `GameViewable`, `GameBuilder`) plutôt que les classes concrètes ?
- [ ] Si j'ai ajouté une Strategy ou un Deck, ai-je bien mis à jour l'**enum** (`EvaluatorType` / `DeckType`) et la **Factory** (`EvaluateFactory` / `DeckFactory`) ?
- [ ] Le `GameController` est-il resté intact (ou minimalement modifié) ?
- [ ] Les cartes sont-elles bien retournées au `Deck` dans `rebuildDeck()` si plusieurs manches s'enchaînent ?
