package CardGame.CharacterCards;

import CardGame.Elements.Element;
import CardGame.Player;
import CardGame.StatusEffects.StatusEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class CharacterCard implements CharacterCardInterface {
    private int currentHealth, currentDamage, shield, currentUltimatePoints;
    private final int damage, ultimatePoints, health, firstSkillCooldown;
    private final String name, cardClass;
    private final Element element;
    private boolean isFirstSkillUsed, isElementBuffed;
    private int firstSkillUsedTurn = 0;
    private final List<StatusEffect> statusEffects = new ArrayList<>();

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

    protected boolean dealDamage(Player opponent, int... cardIndices) {
        int bonusDamage = getIsElementBuffed() ? getCurrentDamage() : 0;
        boolean anyHit = false;
        for (int cardIndex : cardIndices) {
            CharacterCard target = opponent.getCharacterCards()[cardIndex];
            if (target.getCurrentHealth() > 0) {
                int calculatedDamage = getDamage() + bonusDamage + getElement().strength(target);
                setCurrentDamage(calculatedDamage);
                if (target.receiveAttack(this, calculatedDamage)) {
                    anyHit = true;
                }
            }
        }
        return anyHit;
    }

    public boolean receiveAttack(CharacterCard attacker, int incomingDamage) {
        if (incomingDamage <= 0 || currentHealth <= 0) {
            return false;
        }

        // Check onBeforeDamage hooks (e.g. Dodge)
        for (StatusEffect effect : new ArrayList<>(statusEffects)) {
            if (effect.isActive() && effect.onBeforeDamage(this, attacker, incomingDamage)) {
                return false;
            }
        }

        int healthLost = takeDamage(incomingDamage);

        // Trigger onAfterDamage hooks (e.g. Thorns) only if the defender actually lost health and survived
        if (healthLost > 0 && currentHealth > 0) {
            for (StatusEffect effect : new ArrayList<>(statusEffects)) {
                if (effect.isActive()) {
                    effect.onAfterDamage(this, attacker, healthLost);
                }
            }
        }

        return true;
    }

    public int takeDamage(int incomingDamage) {
        if (incomingDamage <= 0 || currentHealth <= 0) {
            return 0;
        }
        int remainingDamage = incomingDamage;
        if (shield > 0) {
            if (shield >= remainingDamage) {
                shield -= remainingDamage;
                return 0;
            } else {
                remainingDamage -= shield;
                shield = 0;
            }
        }
        int healthLost = Math.min(currentHealth, remainingDamage);
        currentHealth -= healthLost;
        return healthLost;
    }

    public void heal(int amount) {
        if (amount <= 0 || currentHealth <= 0) {
            return;
        }
        currentHealth = Math.min(health, currentHealth + amount);
    }

    protected void consumeElement(Player player) {
        if (getIsElementBuffed()) {
            player.setElementBuffUsedTurn(player.getTurn());
            setIsElementBuffed(false);
        }
        setCurrentDamage(0);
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

    public void addStatusEffect(StatusEffect statusEffect) {
        statusEffects.add(statusEffect);
    }

    public void addOrRefreshStatusEffect(StatusEffect newEffect) {
        for (StatusEffect effect : statusEffects) {
            if (effect.getClass().equals(newEffect.getClass()) && effect.isActive()) {
                effect.setRemainingTurns(Math.max(effect.getRemainingTurns(), newEffect.getRemainingTurns()));
                return;
            }
        }
        statusEffects.add(newEffect);
    }

    public void processStatusEffects() {
        Iterator<StatusEffect> effects = statusEffects.iterator();
        while (effects.hasNext()) {
            StatusEffect effect = effects.next();
            effect.process(this);
            if (!effect.isActive()) {
                effects.remove();
            }
        }
    }

    public boolean getIsFirstSkillUsed() {
        return isFirstSkillUsed;
    }

    public void setIsFirstSkillUsed(boolean pIsFirstSkillUsed) {
        this.isFirstSkillUsed = pIsFirstSkillUsed;
    }

    public int getFirstSkillUsedTurn() {
        return firstSkillUsedTurn;
    }

    public void setFirstSkillUsedTurn(int firstSkillUsedTurn) {
        this.firstSkillUsedTurn = firstSkillUsedTurn;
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
        this.shield = Math.max(0, shield);
    }

    public int getHealth() {
        return health;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public void setCurrentHealth(int targetHealth) {
        int diff = targetHealth - this.currentHealth;
        if (diff < 0) {
            takeDamage(-diff);
        } else if (diff > 0) {
            heal(diff);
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
        if (currentUltimatePoints == 0) {
            this.currentUltimatePoints = 0;
        } else {
            this.currentUltimatePoints = Math.min(ultimatePoints, currentUltimatePoints);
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
}
