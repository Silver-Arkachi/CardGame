package CardGame.CharacterCards;

import CardGame.Elements.Physical;
import CardGame.Player;
import CardGame.StatusEffects.Poison;

public class Krankenschwester extends CharacterCard {
    public Krankenschwester() {
        super("Krankenschwester", 9, 1, 5, 0, 2, new Physical("Physical"), "Support");
    }

    @Override
    public boolean normalAttack(Player player, Player opponent) {
        CharacterCard target = opponent.getCharacterCards()[opponent.getActiveCard()];
        boolean hit = dealDamage(opponent, opponent.getActiveCard());
        if (hit) {
            System.out.println("Krankenschwester deals " + getCurrentDamage() + " damage to " + target.getName() + ".");
            if (target.getCurrentHealth() > 0) {
                target.addStatusEffect(new Poison(3, 1));
                System.out.println(target.getName() + " is poisoned for 3 turns and will take 1 damage each turn.");
            }
        }
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 1);
        consumeElement(player);
        return true;
    }

    @Override
    public void normalAttackDescription() {
        System.out.println("Krankenschwester attacks an enemy card for 1 damage and poisons it for 3 turns, dealing 1 damage each turn.");
    }

    @Override
    public boolean firstSkill(Player player, Player opponent) {
        CharacterCard cardToHeal = chooseCardToHeal(player);
        if (cardToHeal == null) {
            return false;
        }

        cardToHeal.heal(3);
        System.out.println("The Krankenschwester heals " + cardToHeal.getName() + " by 3 HP.");
        setIsFirstSkillUsed(true);
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 2);
        consumeElement(player);
        return true;
    }

    @Override
    public void firstSkillDescription() {
        System.out.println("Krankenschwester heals an allied card by 3 HP.");
    }

    @Override
    public boolean ultimateSkill(Player player, Player opponent) {
        CharacterCard cardToHeal = chooseCardToHeal(player);
        if (cardToHeal == null) {
            return false;
        }

        int missingHealth = cardToHeal.getHealth() - cardToHeal.getCurrentHealth();
        cardToHeal.heal(missingHealth * 75 / 100);
        System.out.println("The Krankenschwester heals " + cardToHeal.getName() + " for 75% of its missing HP.");
        setCurrentUltimatePoints(0);
        consumeElement(player);
        return true;
    }

    @Override
    public void ultimateSkillDescription() {
        System.out.println("Krankenschwester restores 75% of an allied card's missing HP. Requires 5 points.");
    }

    private CharacterCard chooseCardToHeal(Player player) {
        while (true) {
            System.out.println("Choose an allied card from 1 to 3 to heal:");
            int cardNumber;
            try {
                cardNumber = player.getScanner().nextInt();
            } catch (Exception exception) {
                System.out.println("Error: only numbers are allowed.");
                player.getScanner().next();
                continue;
            }
            if (cardNumber < 1 || cardNumber > 3 || player.getCharacterCards()[cardNumber - 1].getCurrentHealth() <= 0) {
                System.out.println("Error: choose a living card from 1 to 3.");
                continue;
            }
            return player.getCharacterCards()[cardNumber - 1];
        }
    }
}
