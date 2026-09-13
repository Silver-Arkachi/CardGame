package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public class Chemical extends Element {
    public Chemical(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public int strength(Player opponent) {
        for (CharacterCard card : opponent.getCharacterCards()) {
            if (card.getElement().name.equals("Physical") || card.getElement().name.equals("Astral")) {
                return 1;
            }
        }
        return 0;
    }

    public void passiveEffect(Player player, Player opponent) {
        CharacterCard activeCard = player.getCharacterCards()[player.getActiveCard()];
        if (activeCard.getElement().name.equals("Chemical") && activeCard.getHealth() < 6
                && (int) (Math.random() * 2) == 0) {
            CharacterCard target = opponent.getCharacterCards()[opponent.getActiveCard()];
            target.setCurrentHealth(target.getHealth() - 1);
        }
    }

    public void elementDescription() {
        System.out.println("Chemical cards can damage the opponent.");
    }
}
