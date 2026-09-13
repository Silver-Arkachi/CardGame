package CardGame.CharacterCards;

import CardGame.Elements.Physical;
import CardGame.Player;

public class Krankenschwester extends CharacterCard {
    public Krankenschwester() {
        super("Krankenschwester", 9, 1, 5, 0, 2, new Physical("Physical"), "Healer");
    }

    @Override
    public void normalAttack(Player player, Player opponent) {
        dealDamage(opponent, opponent.getActiveCard());
        CharacterCard target = opponent.getCharacterCards()[opponent.getActiveCard()];
        System.out.println("Nurse deals " + getCurrentDamage() + " damage to " + target.getName() + ".");
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 1);
        consumeElement(player);
    }

    @Override
    public void normalAttackDescription() {
        System.out.println("Krankenschwester attacks an enemy card with her needle for 1 damage.");
    }

    @Override
    public void firstSkill(Player player, Player opponent) {
        CharacterCard cardToHeal = chooseCardToHeal(player);
        if (cardToHeal == null) {
            return;
        }

        cardToHeal.setCurrentHealth(cardToHeal.getCurrentHealth() + 3);
        System.out.println("The Krankenschwester heals " + cardToHeal.getName() + " by 3 HP.");
        setIsFirstSkillUsed(true);
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 2);
        consumeElement(player);
    }

    @Override
    public void firstSkillDescription() {
        System.out.println("Krankenschwester heals an allied card by 3 HP.");
    }

    @Override
    public void ultimateSkill(Player player, Player opponent) {
        CharacterCard cardToHeal = chooseCardToHeal(player);
        if (cardToHeal == null) {
            ultimateSkill(player, opponent);
            return;
        }

        int missingHealth = cardToHeal.getHealth() - cardToHeal.getCurrentHealth();
        cardToHeal.setCurrentHealth(cardToHeal.getCurrentHealth() + (missingHealth * 75 / 100));
        System.out.println("The Krankenschwester heals " + cardToHeal.getName() + " for 75% of its missing HP.");
        setCurrentUltimatePoints(0);
        consumeElement(player);
    }

    @Override
    public void ultimateSkillDescription() {
        System.out.println("Krankenschwester restores 75% of an allied card's missing HP. Requires 5 points.");
    }

    private CharacterCard chooseCardToHeal(Player player) {
        System.out.println("Choose an allied card from 1 to 3 to heal:");
        int cardNumber;
        try {
            cardNumber = player.getScanner().nextInt();
        } catch (Exception exception) {
            System.out.println("Error: only numbers are allowed.");
            return null;
        }
        if (cardNumber < 1 || cardNumber > 3 || player.getCharacterCards()[cardNumber - 1].getCurrentHealth() <= 0) {
            System.out.println("Error: choose a living card from 1 to 3.");
            return null;
        }
        return player.getCharacterCards()[cardNumber - 1];
    }
}
