package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public class Holy extends Element {
    public Holy(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public int strength(Player opponent) {
        for (CharacterCard card : opponent.getCharacterCards()) {
            if (card.getElement().name.equals("Magic") || card.getElement().name.equals("Chemical")) {
                return 1;
            }
        }
        return 0;
    }

    public void passiveEffect(Player player, Player opponent) {
        CharacterCard activeCard = player.getCharacterCards()[player.getActiveCard()];
        activeCard.setShield(activeCard.getShield() + 1);
    }

    public void elementDescription() {
        System.out.println("The active Holy card gains shield.");
    }
}
