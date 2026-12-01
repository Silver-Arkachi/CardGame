package CardGame.CharacterCards;

import CardGame.Elements.Physical;
import CardGame.Player;

public class BaumMensch extends CharacterCard {
    public BaumMensch() {
        super("Tree Person", 17, 2, 7, 0, 2, new Physical("Physical"), "Tank");
    }

    @Override
    public boolean normalAttack(Player player, Player opponent) {
        CharacterCard target = opponent.getCharacterCards()[opponent.getActiveCard()];
        if (dealDamage(opponent, opponent.getActiveCard())) {
            System.out.println("Tree Person attacks " + target.getName() + " and deals " + getCurrentDamage() + " damage.");
        }
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 1);
        consumeElement(player);
        return true;
    }

    @Override
    public void normalAttackDescription() {
        System.out.println("Tree Person hits the selected enemy with vines for 2 damage.");
    }

    @Override
    public boolean firstSkill(Player player, Player opponent) {
        setShield(getShield() + 2);
        System.out.println("Tree Person gains " + getShield() + " shield.");
        setIsFirstSkillUsed(true);
        setCurrentUltimatePoints(getCurrentUltimatePoints() + 2);
        consumeElement(player);
        return true;
    }

    @Override
    public void firstSkillDescription() {
        System.out.println("Tree Person gains 2 shield by surrounding itself with vines.");
    }

    @Override
    public boolean ultimateSkill(Player player, Player opponent) {
        for (CharacterCard characterCard : player.getCharacterCards()) {
            if (characterCard.getCurrentHealth() > 0) {
                characterCard.setShield(characterCard.getShield() + 3);
                System.out.println(characterCard.getName() + " gains " + characterCard.getShield() + " shield.");
            }
        }

        setCurrentUltimatePoints(0);
        consumeElement(player);
        return true;
    }

    @Override
    public void ultimateSkillDescription() {
        System.out.println("Tree Person gives every allied card 3 shield. Requires 7 points.");
    }
}
