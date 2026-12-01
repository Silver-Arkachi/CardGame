package CardGame.Elements;

import CardGame.CharacterCards.CharacterCard;
import CardGame.Player;

public interface ElementInterface {
    int strength(CharacterCard target);
    void passiveEffect(Player player, Player opponent);
    void elementDescription();
}
