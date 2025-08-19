
import javax.swing.*;
import java.awt.*;

public class BlackjackGUI extends JFrame {

    private Deck deck;
    private Player player;
    private Dealer dealer;

    private JPanel playerHandPanel;
    private JPanel dealerHandPanel;
    private JLabel playerScoreLabel;
    private JLabel dealerScoreLabel;
    private JLabel messageLabel;

    private JButton hitButton;
    private JButton standButton;
    private JButton playAgainButton;

    public BlackjackGUI() {
        // Frame setup
        setTitle("Blackjack");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- North Panel (Dealer) ---
        JPanel dealerPanel = new JPanel(new BorderLayout());
        dealerPanel.setBorder(BorderFactory.createTitledBorder("Dealer's Hand"));
        dealerHandPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        dealerScoreLabel = new JLabel("Score: ?");
        dealerPanel.add(dealerHandPanel, BorderLayout.CENTER);
        dealerPanel.add(dealerScoreLabel, BorderLayout.SOUTH);

        // --- Center Panel (Player) ---
        JPanel playerPanel = new JPanel(new BorderLayout());
        playerPanel.setBorder(BorderFactory.createTitledBorder("Player's Hand"));
        playerHandPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        playerScoreLabel = new JLabel("Score: 0");
        playerPanel.add(playerHandPanel, BorderLayout.CENTER);
        playerPanel.add(playerScoreLabel, BorderLayout.SOUTH);

        // --- South Panel (Controls and Messages) ---
        JPanel southPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        hitButton = new JButton("Hit");
        standButton = new JButton("Stand");
        playAgainButton = new JButton("Play Again");
        buttonPanel.add(hitButton);
        buttonPanel.add(standButton);
        buttonPanel.add(playAgainButton);

        messageLabel = new JLabel("Welcome to Blackjack!", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Serif", Font.BOLD, 20));

        southPanel.add(buttonPanel, BorderLayout.NORTH);
        southPanel.add(messageLabel, BorderLayout.SOUTH);

        // Add panels to frame
        add(dealerPanel, BorderLayout.NORTH);
        add(playerPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        // --- Action Listeners ---
        hitButton.addActionListener(e -> playerHits());
        standButton.addActionListener(e -> playerStands());
        playAgainButton.addActionListener(e -> startNewGame());

        // Start the first game
        startNewGame();
    }

    private void startNewGame() {
        deck = new Deck();
        deck.shuffle();

        player = new Player();
        dealer = new Dealer();

        // Initial deal
        player.addCard(deck.deal());
        dealer.addCard(deck.deal());
        player.addCard(deck.deal());
        dealer.addCard(deck.deal());

        updateHands(true);

        messageLabel.setText("Your turn. Hit or Stand?");
        hitButton.setEnabled(true);
        standButton.setEnabled(true);
        playAgainButton.setVisible(false);
    }

    private void playerHits() {
        player.addCard(deck.deal());
        updateHands(true);

        if (player.getHandValue() > 21) {
            messageLabel.setText("Bust! You lose.");
            endGame();
        }
    }

    private void playerStands() {
        hitButton.setEnabled(false);
        standButton.setEnabled(false);

        // Dealer's turn
        while (dealer.getHandValue() < 17) {
            dealer.addCard(deck.deal());
        }

        updateHands(false);
        determineWinner();
        playAgainButton.setVisible(true);
    }

    private void determineWinner() {
        int playerScore = player.getHandValue();
        int dealerScore = dealer.getHandValue();

        if (playerScore > 21) {
            messageLabel.setText("Player busts! Dealer wins.");
        } else if (dealerScore > 21) {
            messageLabel.setText("Dealer busts! Player wins.");
        } else if (playerScore > dealerScore) {
            messageLabel.setText("Player wins!");
        } else if (dealerScore > playerScore) {
            messageLabel.setText("Dealer wins!");
        } else {
            messageLabel.setText("It's a push (tie)!");
        }
    }

    private void endGame() {
        hitButton.setEnabled(false);
        standButton.setEnabled(false);
        playAgainButton.setVisible(true);
        updateHands(false); // Show dealer's full hand
    }

    private void updateHands(boolean hideDealerFirstCard) {
        // Clear current hands
        playerHandPanel.removeAll();
        dealerHandPanel.removeAll();

        // Player's hand
        for (int i = 0; i < player.cardCount; i++) {
            playerHandPanel.add(createCardPanel(player.hand[i]));
        }
        playerScoreLabel.setText("Score: " + player.getHandValue());

        // Dealer's hand
        for (int i = 0; i < dealer.cardCount; i++) {
            if (i == 0 && hideDealerFirstCard) {
                dealerHandPanel.add(createHiddenCardPanel());
            } else {
                dealerHandPanel.add(createCardPanel(dealer.hand[i]));
            }
        }
        if (hideDealerFirstCard) {
            dealerScoreLabel.setText("Score: ?");
        } else {
            dealerScoreLabel.setText("Score: " + dealer.getHandValue());
        }

        // Repaint panels
        playerHandPanel.revalidate();
        playerHandPanel.repaint();
        dealerHandPanel.revalidate();
        dealerHandPanel.repaint();
    }

    private JPanel createCardPanel(Card card) {
        JPanel cardPanel = new JPanel();
        cardPanel.setPreferredSize(new Dimension(100, 150));
        cardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cardPanel.setLayout(new BorderLayout(5, 5));
        
        String cardText = card.toString().replace(" of ", "\n");
        String[] parts = cardText.split("\\n");

        JLabel rankLabel = new JLabel(parts[0], SwingConstants.CENTER);
        rankLabel.setFont(new Font("Arial", Font.BOLD, 24));
        
        JLabel suitLabel = new JLabel(parts[1], SwingConstants.CENTER);
        suitLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        cardPanel.add(rankLabel, BorderLayout.CENTER);
        cardPanel.add(suitLabel, BorderLayout.SOUTH);

        return cardPanel;
    }

    private JPanel createHiddenCardPanel() {
        JPanel cardPanel = new JPanel();
        cardPanel.setPreferredSize(new Dimension(100, 150));
        cardPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        cardPanel.setBackground(Color.DARK_GRAY);
        JLabel label = new JLabel("HIDDEN");
        label.setForeground(Color.WHITE);
        cardPanel.add(label);
        return cardPanel;
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BlackjackGUI().setVisible(true);
        });
    }
}
