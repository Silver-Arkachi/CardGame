package CardGame.UtilityCards;

import CardGame.Player;

public interface UtilityCardInterface {
    void useUtilityCard(Player player, Player opponent);
    void utilityCardDescription();
}
