package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public class Astral extends Element {
    public Astral(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public int strength(Player opponent) {
        for (CharacterCard card : opponent.getCharacterCards()) {
            if (card.getElement().name.equals("Magic") || card.getElement().name.equals("Holy")) {
                return 1;
            }
        }
        return 0;
    }

    public void passiveEffect(Player player, Player opponent) {
        if ((int) (Math.random() * 4) + 1 == 4) {
            opponent.getCharacterCards()[opponent.getActiveCard()].setCurrentDamage(0);
        }
    }

    public void elementDescription() {
        System.out.println("Astral cards can dodge.");
    }
}
