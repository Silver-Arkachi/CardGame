package CardGame.Elements;

public abstract class Element implements ElementInterface {
    protected String name;
    protected int buffCooldown;

    public Element(String name, int buffCooldown) {
        this.name = name;
        this.buffCooldown = buffCooldown;
    }

    public String getName() {
        return name;
    }

    public int getBuffCooldown() {
        return buffCooldown;
    }
}
