class Player extends Hand implements ICardHolder {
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

        // Adjust Aces from 11 to 1 if over 21
        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }


    @Override
    public void printHand(boolean hideFirstCard) {
        for (int i = 0; i < cardCount; i++) {
            if (i == 0 && hideFirstCard) {
                System.out.println("Hidden card");
            } else {
                System.out.println(hand[i]);
            }
        }

        if (!hideFirstCard) {
            System.out.println("Total value: " + getHandValue());
        }
    }

}