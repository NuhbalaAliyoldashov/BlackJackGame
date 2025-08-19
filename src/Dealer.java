class Dealer extends Hand implements ICardHolder {

    @Override
    public void addCard(Card card) {

        if (cardCount < hand.length) {
            hand[cardCount++] = card;
        }
    }

    @Override
    public int getHandValue() {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < cardCount; i++) {
            int value = hand[i].getValue();
            total += value;
            if (hand[i].toString().startsWith("Ace")) {
                aceCount++;
            }
        }

        while (total > 21 && aceCount > 0) {
            total -= 10; // Ace: 11 → 1
            aceCount--;
        }

        return total;
    }

    @Override
    public void printHand(boolean hideFirstCard) {
        System.out.println("Dilerin Kartları:");
        for (int i = 0; i < cardCount; i++) {
            if (i == 0 && hideFirstCard) {
                System.out.println("[Gizli Kart]");
            } else {
                System.out.println(hand[i]);
            }
        }

        if (!hideFirstCard) {
            System.out.println("Cəmi xal: " + getHandValue());
        }
    }
}
