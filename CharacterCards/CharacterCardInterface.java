package CardGame.CharacterCards;

import CardGame.Player;

public interface CharacterCardInterface {
    void normalAttack(Player player, Player opponent);

    void firstSkill(Player player, Player opponent);

    void ultimateSkill(Player player, Player opponent);

    void characterDescription();

    void normalAttackDescription();

    void firstSkillDescription();

    void ultimateSkillDescription();
}
