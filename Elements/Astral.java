package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;
import CardGame.StatusEffects.Dodge;

public class Astral extends Element {
    public Astral(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public Astral(String name) {
        super(name, 0);
    }

    @Override
    public int strength(CharacterCard target) {
        String targetElement = target.getElement().getName();
        if (targetElement.equals("Magic") || targetElement.equals("Holy")) {
            return 1;
        }
        return 0;
    }

    @Override
    public void passiveEffect(Player player, Player opponent) {
        CharacterCard activeCard = player.getCharacterCards()[player.getActiveCard()];
        if (activeCard.getElement().name.equals("Astral")) {
            activeCard.addOrRefreshStatusEffect(new Dodge(1, 0.20));
        }
    }

    @Override
    public void elementDescription() {
        System.out.println("Astral cards have a 20% chance to dodge incoming damage.");
    }
}
