package com.iut.cards.view;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.WindowConstants;

import com.iut.cards.controller.GameController;
import com.iut.cards.model.Rank;
import com.iut.cards.model.Suit;

public class GameSwing implements GameViewable {

    GameController controller;
    JButton btnAddGameView;
    JButton btnAddPlayer;
    JButton btnDealCards;
    JButton btnFindWinner;
    JTextArea textArea;
    static char nextPlayerName = 'A';

    public GameSwing() {
        // TODO Auto-generated constructor stub
    }

    public void createAndShowGUI() {
        JFrame frame = new JFrame("MVC-SOLID-Game1");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));

        addAddGameViewButton(contentPane);
        addAddPlayerButton(contentPane);
        addDealCardsButton(contentPane);
        addFindWinnerButton(contentPane);
        addControllerCommandTracker(contentPane);

        frame.setVisible(true);
    }

    private void addAddGameViewButton(Container contentPane) {
        btnAddGameView = new JButton("Add View");
        addCenteredComponent(btnAddGameView, contentPane);
        btnAddGameView.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                GameSwing newView = new GameSwing();
                newView.createAndShowGUI();
                controller.addView(newView);
            }
        });
    }

    private void addAddPlayerButton(Container contentPane) {
        btnAddPlayer = new JButton("Add A Player");
        addCenteredComponent(btnAddPlayer, contentPane);
        btnAddPlayer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.append("Current players:\n");
                controller.addPlayer("Player " + nextPlayerName++);
            }
        });
    }

    private void addDealCardsButton(Container contentPane) {
        btnDealCards = new JButton("Deal Cards");
        addCenteredComponent(btnDealCards, contentPane);
        btnDealCards.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.append("Cards dealt:\n");
                controller.startGame();
            }
        });
    }

    private void addFindWinnerButton(Container contentPane) {
        btnFindWinner = new JButton("Find Winner");
        addCenteredComponent(btnFindWinner, contentPane);
        btnFindWinner.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textArea.append("Show your cards:\n");
                controller.flipCard();
            }
        });
    }

    private void addControllerCommandTracker(Container contentPane) {
        textArea = new JTextArea("Game Status\n", 100, 1);
        JScrollPane scrollPane = new JScrollPane(textArea);
        addCenteredComponent(scrollPane, contentPane);
        textArea.setSize(500, 500);
    }

    private void appendText(String text) {
        textArea.append(text + "\n");
        textArea.setCaretPosition(textArea.getDocument().getLength());
    }

    private void addCenteredComponent(JComponent component, Container contentPane) {
        component.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPane.add(component);
    }

    @Override
    public void setController(GameController controller) {
        this.controller = controller;
    }

    @Override
    public void promptForPlayerName() {
        System.out.println("Enter Player Name:");
    }

    @Override
    public void promptForFlip() {
        System.out.println("Press enter to reveal cards");
    }

    @Override
    public void promptForNewGame() {
        System.out.println("Press enter to deal again");
    }

    @Override
    public void showPlayerName(int playerIndex, String playerName) {
        appendText("[" + playerIndex + "][" + playerName + "]");
    }

    @Override
    public void showFaceDownCardForPlayer(int playerIndex, String playerName) {
        appendText("[" + playerName + "][][]");
    }

    @Override
    public void showCardForPlayer(int playerIndex, String playerName, Rank rank, Suit suit) {
        appendText("[" + playerName + "][" + rank + ":" + suit + "]");
    }

    @Override
    public void showWinner(String winnerName) {
        String sName = winnerName.toString();
        appendText("Winner!\n" + sName);
    }
}
