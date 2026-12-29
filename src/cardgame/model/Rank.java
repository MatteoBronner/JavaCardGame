package cardgame.model;
public enum Rank {
    ACE(1),
    TWO(2), 
    THREE(3), 
    FOUR(4), 
    FIVE(5), 
    SIX(6), 
    SEVEN(7),
    EIGHT(8), 
    NINE(9), 
    TEN(10), 
    JACK(11), 
    QUEEN(12), 
    KING(13);

    private final int number;

    Rank(int number) {
        this.number = number;
    }

    public int getNumber() {
        return this.number;
    }

    public static Rank getRankByNumber(int i) {
        for(Rank rank: Rank.values()) {
            if(rank.getNumber() == i) {
                return rank;
            }
        }

        throw new IllegalArgumentException("No rank with number " + i);
    }
}
