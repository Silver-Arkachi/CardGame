package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;
import CardGame.StatusEffects.Thorns;

public class Chemical extends Element {
    public Chemical(String name, int buffCooldown) {
        super(name, buffCooldown);
    }

    public Chemical(String name) {
        super(name, 0);
    }

    @Override
    public int strength(CharacterCard target) {
        String targetElement = target.getElement().getName();
        if (targetElement.equals("Physical") || targetElement.equals("Astral")) {
            return 1;
        }
        return 0;
    }

    @Override
    public void passiveEffect(Player player, Player opponent) {
        CharacterCard activeCard = player.getCharacterCards()[player.getActiveCard()];
        if (activeCard.getElement().name.equals("Chemical")) {
            activeCard.addOrRefreshStatusEffect(new Thorns(1, 0.50, 1));
        }
    }

    @Override
    public void elementDescription() {
        System.out.println("Chemical cards have a 50% chance to deal 1 thorns damage when attacked.");
    }
}
