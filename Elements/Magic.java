package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public class Magic extends Element {
    public Magic(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public Magic(String name) {
        super(name, 0);
    }

    @Override
    public int strength(CharacterCard target) {
        String targetElement = target.getElement().getName();
        if (targetElement.equals("Physical") || targetElement.equals("Chemical")) {
            return 1;
        }
        return 0;
    }

    @Override
    public void passiveEffect(Player player, Player opponent) {
        for (CharacterCard card : player.getCharacterCards()) {
            if (card.getCurrentHealth() > 0 && card.getElement().name.equals("Magic")) {
                card.heal(1);
            }
        }
    }

    @Override
    public void elementDescription() {
        System.out.println("Magic cards recover 1 health each turn.");
    }
}
