package logic;

import java.util.ArrayList;

public class UnitDeck {
    private ArrayList<CardCounter> cardsInDeck;
    private String deckName;

    public UnitDeck (String deckName) {
        ArrayList<CardCounter> tmp = new ArrayList<>();
        setCardsInDeck(tmp);
        setDeckName(deckName);
    }

    public void addCard(UnitCard newCard, int count) {
        boolean found = false;
        if (count > 0) {
            for (CardCounter tmp : cardsInDeck) {
                if (newCard.equals(tmp.getCard())) {
                    tmp.setCount(tmp.getCount()+count);
                    found = true;
                    break;
                }
            }
            if (!found) {
                CardCounter cardCounter = new CardCounter(newCard, count);
                cardsInDeck.add(cardCounter);
            }
        }
    }

    public void removeCard(UnitCard toRemove, int count) {
        if (count <= 0) return;
        for (int i = 0; i < cardsInDeck.size(); i++) {
            if (toRemove.equals((cardsInDeck.get(i)).getCard())) {
                if ((cardsInDeck.get(i)).getCount()-count <= 0) {
                    cardsInDeck.remove(i);
                }
                else {
                    (cardsInDeck.get(i)).setCount((cardsInDeck.get(i)).getCount()-count);
                }
                break;
            }
        }
    }
    public int cardCount() {
        int sum = 0;
        for (CardCounter tmp : cardsInDeck) {
            sum += tmp.getCount();
        }
        return sum;
    }

    public boolean existsInDeck(UnitCard card) {
        boolean found = false;
        for (CardCounter tmp : cardsInDeck) {
            if (card.equals(tmp.getCard()) && tmp.getCount() > 0) {
                found = true;
            }
        }
        return found;
    }

    public boolean equals(UnitDeck other) {
        return (this.deckName).equals(other.deckName);
    }

    public void setCardsInDeck(ArrayList<CardCounter> cardsInDeck) {
        this.cardsInDeck = cardsInDeck;
    }

    public void setDeckName(String deckName) {
        if (deckName == null || deckName.isBlank()) {
            this.deckName = "Untitled Deck";
        }
        else {
            this.deckName = deckName;
        }
    }

    public ArrayList<CardCounter> getCardsInDeck() {
        return cardsInDeck;
    }

    public String getDeckName() {
        return deckName;
    }
}
