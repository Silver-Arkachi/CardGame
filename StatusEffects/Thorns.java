package CardGame.StatusEffects;

import CardGame.CharacterCards.CharacterCard;

public class Thorns extends StatusEffect {
    private final double chance;
    private final int damage;

    public Thorns(int remainingTurns, double chance, int damage) {
        super(remainingTurns);
        this.chance = chance;
        this.damage = damage;
    }

    @Override
    protected void applyEffect(CharacterCard target) {
        // Thorns is reactive and triggers after taking damage from an attacker
    }

    @Override
    public void onAfterDamage(CharacterCard defender, CharacterCard attacker, int damageTaken) {
        if (defender.getCurrentHealth() > 0 && attacker != null && attacker.getCurrentHealth() > 0
                && damageTaken > 0 && Math.random() < chance) {
            System.out.println(defender.getName() + "'s thorns deal " + damage + " damage back to " + attacker.getName() + "!");
            attacker.takeDamage(damage);
        }
    }

    public double getChance() {
        return chance;
    }

    public int getDamage() {
        return damage;
    }
}
