import java.util.Random;
class Deck {
    private Card[] cards;
    private int cardsInDeck;
    private Random random;



    public Deck() {
        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};

        this.cards = new Card[52];
        this.cardsInDeck = 0;
        this.random = new Random();

        for (String suit : suits) {
            for (String rank : ranks) {
                cards[cardsInDeck++] = new Card(suit, rank);
            }
        }
    }


    public void shuffle() {
        for (int i = cardsInDeck - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Card temp = cards[i];
            cards[i] = cards[j];
            cards[j] = temp;
        }
    }


    public Card deal() {
        if (cardsInDeck == 0) return null;
        return cards[--cardsInDeck];
    }

}