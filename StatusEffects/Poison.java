package CardGame.StatusEffects;

import CardGame.CharacterCards.CharacterCard;

public class Poison extends StatusEffect {
    private final int damage;

    public Poison(int remainingTurns, int damage) {
        super(remainingTurns);
        this.damage = damage;
    }

    @Override
    protected void applyEffect(CharacterCard target) {
        if (target.getCurrentHealth() <= 0) {
            return;
        }
        target.takeDamage(damage);
        System.out.println(target.getName() + " takes " + damage + " poison damage.");
    }

    public int getDamage() {
        return damage;
    }
}
