package CardGame.UtilityCards;

public abstract class UtilityCard implements UtilityCardInterface {
    protected String name;
    protected int duration;

    public UtilityCard(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }
}
