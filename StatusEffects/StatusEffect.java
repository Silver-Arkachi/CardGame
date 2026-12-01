package CardGame.StatusEffects;

import CardGame.CharacterCards.CharacterCard;

public abstract class StatusEffect {
    private int remainingTurns;

    protected StatusEffect(int remainingTurns) {
        this.remainingTurns = remainingTurns;
    }

    public boolean isActive() {
        return remainingTurns > 0;
    }

    public int getRemainingTurns() {
        return remainingTurns;
    }

    public void setRemainingTurns(int remainingTurns) {
        this.remainingTurns = remainingTurns;
    }

    public void process(CharacterCard target) {
        if (!isActive()) {
            return;
        }

        applyEffect(target);
        remainingTurns--;
    }

    protected abstract void applyEffect(CharacterCard target);

    public boolean onBeforeDamage(CharacterCard defender, CharacterCard attacker, int incomingDamage) {
        return false;
    }

    public void onAfterDamage(CharacterCard defender, CharacterCard attacker, int damageTaken) {
    }
}
