package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public class Physical extends Element {
    public Physical(String name) {
        super(name, 2);
    }

    @Override
    public int strength(CharacterCard target) {
        String targetElement = target.getElement().getName();
        if (targetElement.equals("Holy") || targetElement.equals("Astral")) {
            return 1;
        }
        return 0;
    }

    @Override
    public void passiveEffect(Player player, Player opponent) {
        CharacterCard activeCard = player.getCharacterCards()[player.getActiveCard()];
        if (!activeCard.getIsElementBuffed()
                && player.getTurn() - player.getElementBuffUsedTurn() >= buffCooldown) {
            activeCard.setIsElementBuffed(true);
            activeCard.setCurrentDamage(1);
        } else {
            activeCard.setCurrentDamage(0);
        }
    }

    @Override
    public void elementDescription() {
        System.out.println("The active Physical card gains 1 damage for one turn.");
    }
}
