package CardGame.CharacterCards;

import CardGame.Elements.Physical;
import CardGame.Player;

public class HobobiusMaximus extends CharacterCard {
    public HobobiusMaximus() {
        super("Hobobius Maximus", 14, 3, 5, 0, 3, new Physical("Physical"), "Assassin");
    }

    @Override
    public boolean normalAttack(Player player, Player opponent) {
        if (dealDamage(opponent, opponent.getActiveCard())) {
            System.out.println("Hobobius Maximus attacks the active enemy for " + getCurrentDamage() + " damage.");
        }
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 1);
        consumeElement(player);
        return true;
    }

    @Override
    public void normalAttackDescription() {
        System.out.println("Hobobius Maximus stabs an enemy card with his sword for 3 damage.");
    }

    @Override
    public boolean firstSkill(Player player, Player opponent) {
        int activeCard = opponent.getActiveCard();
        int nextCard = (activeCard + 1) % opponent.getCharacterCards().length;
        if (dealDamage(opponent, activeCard, nextCard)) {
            System.out.println("Hobobius Maximus attacks the active and next enemy card for " + getCurrentDamage() + " damage.");
        }
        setIsFirstSkillUsed(true);
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 2);
        consumeElement(player);
        return true;
    }

    @Override
    public void firstSkillDescription() {
        System.out.println("Hobobius swings his sword and hits two enemy cards at once.");
    }

    @Override
    public boolean ultimateSkill(Player player, Player opponent) {
        if (dealDamage(opponent, 0, 1, 2)) {
            System.out.println("Hobobius Maximus attacks all enemy cards and deals " + getCurrentDamage() + " damage.");
        }
        setCurrentUltimatePoints(0);
        consumeElement(player);
        return true;
    }

    @Override
    public void ultimateSkillDescription() {
        System.out.println("Hobobius hits all three enemy cards. Requires 5 points.");
    }
}
