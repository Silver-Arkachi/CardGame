package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public class Magic extends Element {
    public Magic(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public int strength(Player opponent) {
        for (CharacterCard card : opponent.getCharacterCards()) {
            if (card.getElement().name.equals("Physical") || card.getElement().name.equals("Chemical")) {
                return 1;
            }
        }
        return 0;
    }

    public void passiveEffect(Player player, Player opponent) {
        for (CharacterCard card : player.getCharacterCards()) {
            if (card.getCurrentHealth() > 0 && card.getElement().name.equals("Magic")) {
                card.setCurrentHealth(card.getHealth() + 1);
            }
        }
    }

    public void elementDescription() {
        System.out.println("Magic cards recover health.");
    }
}
