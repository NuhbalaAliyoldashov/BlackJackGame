class Hand {
    protected Card[] hand;
    protected int cardCount;

    public Hand() {
        hand = new Card[11]; // Max 11 cards in blackjack without busting
        cardCount = 0;
    }

}