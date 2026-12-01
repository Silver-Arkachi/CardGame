package CardGame.CharacterCards;

import CardGame.Player;

public interface CharacterCardInterface {
    boolean normalAttack(Player player, Player opponent);

    boolean firstSkill(Player player, Player opponent);

    boolean ultimateSkill(Player player, Player opponent);

    void characterDescription();

    void normalAttackDescription();

    void firstSkillDescription();

    void ultimateSkillDescription();
}
