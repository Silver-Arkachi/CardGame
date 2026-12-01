package CardGame.StatusEffects;

import CardGame.CharacterCards.CharacterCard;

public class Dodge extends StatusEffect {
    private final double chance;

    public Dodge(int remainingTurns, double chance) {
        super(remainingTurns);
        this.chance = chance;
    }

    @Override
    protected void applyEffect(CharacterCard target) {
        // Dodge is reactive and triggers when taking damage
    }

    @Override
    public boolean onBeforeDamage(CharacterCard defender, CharacterCard attacker, int incomingDamage) {
        if (incomingDamage > 0 && Math.random() < chance) {
            System.out.println(defender.getName() + " dodged the attack!");
            return true;
        }
        return false;
    }

    public double getChance() {
        return chance;
    }
}
