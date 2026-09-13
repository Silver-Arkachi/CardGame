package CardGame;

import CardGame.CharacterCards.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Main {
    public static void gameRules() {
        String rulesPath = "CardGame/Rules.txt";
        try (Stream<String> lines = Files.lines(Path.of(rulesPath))) {
            lines.forEach(System.out::println);
        } catch (IOException e) {
            System.err.println("Fehler beim Lesen Datei: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        CharacterCard[] playerOneCards = new CharacterCard[3], playerTwoCards = new CharacterCard[3];
        Player p1 = new Player(null, playerOneCards, null, 0);
        Player p2 = new Player(null, playerTwoCards, null, 0);

        gameRules();
        p1.setName();
        p2.setName();
        p1.createDeck(p1, playerOneCards);
        p2.createDeck(p2, playerTwoCards);
        p1.changeActiveCard(p1);
        p2.changeActiveCard(p2);

        while (true) {
            p1.setTurn(p1.getTurn() + 1);
            p1.getCharacterCards()[p1.getActiveCard()].getElement().passiveEffect(p1, p2);
            p1.updateFirstSkillCooldown();
            if (p1.checkDefeatedCards(p1, p2)) {
                return;
            }
            p1.checkActiveCard(p1);
            System.out.println("\nPlayer " + p1.getName() + " is on turn " + p1.getTurn());
            p1.chooseAction(p1, p2);

            p2.setTurn(p2.getTurn() + 1);
            p2.getCharacterCards()[p2.getActiveCard()].getElement().passiveEffect(p2, p1);
            p2.updateFirstSkillCooldown();
            if (p2.checkDefeatedCards(p2, p1)) {
                return;
            }
            p2.checkActiveCard(p2);
            System.out.println("\nPlayer " + p2.getName() + " is on turn " + p2.getTurn());
            p2.chooseAction(p2, p1);
        }
    }
}
