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
import com.iut.cards.controller.GameController;

public class GameSwing implements GameViewable {
    GameController controller;

    JButton btnAddPlayer;
    JButton btnDealCards;
    JButton btnFindWinner;
    JButton btnAddGameView;
    JTextArea textArea;
    char nextPlayerName = 'A';

    public void createAndShowGUI() {
        JFrame frame = new JFrame("MVC-SOLID-Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        Container contentPane = frame.getContentPane();
        contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.Y_AXIS));

        addAddPlayerButton(contentPane);
        addDealCardsButton(contentPane);
        addFindWinnerButton(contentPane);
        addAddGameViewButton(contentPane);

        addControllerCommandTracker(contentPane);
        frame.setVisible(true);
    }

    private void addAddPlayerButton(Container contentPane) {
        btnAddPlayer = new JButton("Add A Player");
        addCenteredComponent(btnAddPlayer, contentPane);
        btnAddPlayer.addActionListener(new ActionListener() {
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
            public void actionPerformed(ActionEvent e) {
                textArea.append("Show your cards:\n");
                controller.flipCards();
            }
        });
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

    public GameSwing() {
    }

    @Override
    public void setController(GameController gc) {
        this.controller = gc;
    }

    @Override
    public void showPlayerName(int playerIndex, String playerName) {
        appendText("[" + playerIndex + "][" + playerName + "]");
    }

    @Override
    public void showCardForPlayer(int playerIndex, String playerName, String cardRank, String cardSuit) {
        appendText("[" + playerName + "][" + cardRank + ":" + cardSuit + "]");
    }

    @Override
    public void showWinner(String winnerName) {
        appendText("Winner!\n" + winnerName);
    }

    public void showWinner(StringBuilder winnerName) {
        showWinner(winnerName.toString());
    }

    @Override
    public void showFaceDownCardForPlayer(int playerIndex, String name) {
        appendText("[" + name + "][][]");
    }

    @Override
    public void promptForPlayerName() {
        System.out.println("Enter Player Name:");
        if (btnAddPlayer != null) btnAddPlayer.setEnabled(true);
        if (btnDealCards != null) btnDealCards.setEnabled(nextPlayerName > 'A');
        if (btnFindWinner != null) btnFindWinner.setEnabled(false);
    }

    @Override
    public void promptForFlip() {
        System.out.println("Press enter to reveal cards");
        if (btnAddPlayer != null) btnAddPlayer.setEnabled(false);
        if (btnDealCards != null) btnDealCards.setEnabled(false);
        if (btnFindWinner != null) btnFindWinner.setEnabled(true);
    }

    @Override
    public void promptForNewGame() {
        System.out.println("Press enter to deal again");
        if (btnAddPlayer != null) btnAddPlayer.setEnabled(false);
        if (btnDealCards != null) btnDealCards.setEnabled(true);
        if (btnFindWinner != null) btnFindWinner.setEnabled(false);
    }
}
