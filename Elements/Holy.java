package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public class Holy extends Element {
    public Holy(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public Holy(String name) {
        super(name, 0);
    }

    @Override
    public int strength(CharacterCard target) {
        String targetElement = target.getElement().getName();
        if (targetElement.equals("Magic") || targetElement.equals("Chemical")) {
            return 1;
        }
        return 0;
    }

    @Override
    public void passiveEffect(Player player, Player opponent) {
        CharacterCard activeCard = player.getCharacterCards()[player.getActiveCard()];
        activeCard.setShield(activeCard.getShield() + 1);
    }

    @Override
    public void elementDescription() {
        System.out.println("The active Holy card gains shield.");
    }
}
