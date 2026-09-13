package CardGame.CharacterCards;

import CardGame.Elements.Element;
import CardGame.Player;

public abstract class CharacterCard implements CharacterCardInterface {
    private int currentHealth, currentDamage, shield, currentUltimatePoints;
    private final int damage, ultimatePoints, health, firstSkillCooldown;
    private final String name, cardClass;
    private final Element element;
    private boolean isFirstSkillUsed, isElementBuffed, isPoisoned;

    public CharacterCard(String name, int health, int damage, int ultimatePoints, int shield, int firstSkillCooldown, Element element, String cardClass) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.ultimatePoints = ultimatePoints;
        this.shield = shield;
        this.cardClass = cardClass;
        this.element = element;
        this.currentHealth = health;
        this.firstSkillCooldown = firstSkillCooldown;
    }
    protected void dealDamage(Player opponent, int... cardIndices) {
        setCurrentDamage(getDamage() + getCurrentDamage() + getElement().strength(opponent));
        for (int cardIndex : cardIndices) {
            CharacterCard target = opponent.getCharacterCards()[cardIndex];
            target.setCurrentHealth(target.getCurrentHealth() - getCurrentDamage());
        }
    }
    protected void consumeElement(Player player) {
        if (getIsElementBuffed()) {
            player.setElementBuffUsedTurn(player.getTurn());
            setIsElementBuffed(false);
        }
    }

    @Override
    public void characterDescription() {
        System.out.println("Charakter: " + name);
        System.out.println("Class: " + cardClass);
        System.out.println("Health: " + currentHealth + "/" + health);
        if (shield > 0) {
            System.out.println("Shield: " + shield);
        }
        System.out.println("Element: " + element.getName());
        System.out.println("Ultimate points: " + currentUltimatePoints + "/" + ultimatePoints);
        int displayedCooldown = firstSkillCooldown - 1;
        System.out.println("First skill cooldown: " + displayedCooldown + " turns");
    }

    public void poisonDamage(Player player, Player opponent) {
        if (isPoisoned) {
            CharacterCard activeOpponentCard = opponent.getCharacterCards()[opponent.getActiveCard()];
            activeOpponentCard.setCurrentHealth(activeOpponentCard.getCurrentHealth() - 1);
            System.out.println(name + " ist vergiftet und verliert 1 HP");
        }
    }

    public boolean getIsFirstSkillUsed() {
        return isFirstSkillUsed;
    }
    public void setIsFirstSkillUsed(boolean pIsFirstSkillUsed) {
        this.isFirstSkillUsed = pIsFirstSkillUsed;
    }
    public boolean getIsElementBuffed() {
        return isElementBuffed;
    }
    public void setIsElementBuffed(boolean pIsElementBuffed) {
        this.isElementBuffed = pIsElementBuffed;
    }
    public int getShield() {
        return shield;
    }
    public void setShield(int shield) {
        this.shield = shield;
    }
    public int getHealth() {
        return health;
    }
    public int getCurrentHealth() {
        return currentHealth;
    }
    public void setCurrentHealth(int currentHealth) {
        if (getShield() > 0) {
            if (getShield() >= currentHealth) {
                setShield(getShield() - currentHealth);
                this.currentHealth = currentHealth;
            } else {
                this.currentHealth = currentHealth + getShield();
                setShield(0);
            }
        } else {
            this.currentHealth = currentHealth;
        }
    }
    public int getDamage() {
        return damage;
    }
    public int getCurrentDamage() {
        return currentDamage;
    }
    public void setCurrentDamage(int currentDamage) {
        this.currentDamage = currentDamage;
    }
    public int getCurrentUltimatePoints() {
        return currentUltimatePoints;
    }
    public void setCurrentUltimatePoints(int currentUltimatePoints) {
        if (this.currentUltimatePoints < ultimatePoints) {
            this.currentUltimatePoints = currentUltimatePoints;
        }
    }
    public int getUltimatePoints() {
        return ultimatePoints;
    }
    public String getName() {
        return name;
    }
    public String getCardClass() {
        return cardClass;
    }
    public Element getElement() {
        return element;
    }
    public int getFirstSkillCooldown() {
        return firstSkillCooldown;
    }
    public boolean getIsPoisoned() {
        return isPoisoned;
    }
    public void setIsPoisoned(boolean pIsPoisoned) {
        this.isPoisoned = pIsPoisoned;
    }
}
