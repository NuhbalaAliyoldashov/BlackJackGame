import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String playAgain;

        do {
            System.out.println("--- Blackjack (21) Oyunu Başlayır ---");

            Deck deck = new Deck();
            deck.shuffle();

            Player player = new Player();
            Dealer dealer = new Dealer();

            player.addCard(deck.deal());
            dealer.addCard(deck.deal());
            player.addCard(deck.deal());
            dealer.addCard(deck.deal());

            while (true) {
                System.out.println("\nOyunçunun kartları:");
                player.printHand(false);

                System.out.println("\nDilerin kartları:");
                dealer.printHand(true);

                if (player.getHandValue() > 21) {
                    System.out.println("\nBUST! Uduzdunuz.");
                    break;
                }

                System.out.print("\nHit (H) or Stand (S)? ");
                String choice = scanner.nextLine().trim().toUpperCase();

                if (choice.equals("H")) {
                    player.addCard(deck.deal());
                } else if (choice.equals("S")) {
                    break;
                }
            }

            if (player.getHandValue() <= 21) {
                System.out.println("\nDilerin növbəsi:");
                dealer.printHand(false);

                while (dealer.getHandValue() < 17) {
                    System.out.println("Diler kart çəkir...");
                    dealer.addCard(deck.deal());
                    dealer.printHand(false);
                }
            }

            int playerValue = player.getHandValue();
            int dealerValue = dealer.getHandValue();

            System.out.println("\n-- Nəticə --");
            System.out.println("Oyunçu: " + playerValue);
            System.out.println("Diler: " + dealerValue);

            if (playerValue > 21) {
                System.out.println("Uduzdunuz!");
            } else if (dealerValue > 21 || playerValue > dealerValue) {
                System.out.println("Qazandınız!");
            } else if (playerValue == dealerValue) {
                System.out.println("Bərabərlik!");
            } else {
                System.out.println("Uduzdunuz!");
            }

            System.out.print("\nYenidən oynamaq istəyirsiniz? (Yes/No): ");
            playAgain = scanner.nextLine();

        } while (playAgain.equalsIgnoreCase("Yes"));

        scanner.close();
    }
}
