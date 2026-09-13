package CardGame.Elements;

import CardGame.Player;

public interface ElementInterface {
    int strength(Player opponent);
    void passiveEffect(Player player, Player opponent);
    void elementDescription();
}
