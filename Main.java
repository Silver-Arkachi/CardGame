package CardGame;

import CardGame.CharacterCards.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void gameRules() {
        String rulesPath = "CardGame/Rules.txt";
        if (!Files.exists(Path.of(rulesPath)) && Files.exists(Path.of("Rules.txt"))) {
            rulesPath = "Rules.txt";
        }
        try (Stream<String> lines = Files.lines(Path.of(rulesPath))) {
            lines.forEach(System.out::println);
        } catch (IOException e) {
            System.err.println("Fehler beim Lesen Datei: " + e.getMessage());
        }
    }

    private static boolean playTurn(Player activePlayer, Player opponent) {
        activePlayer.setTurn(activePlayer.getTurn() + 1);
        activePlayer.processStatusEffects();
        if (activePlayer.checkDefeatedCards(activePlayer, opponent)) {
            return true;
        }
        activePlayer.checkActiveCard(activePlayer);
        activePlayer.getCharacterCards()[activePlayer.getActiveCard()].getElement().passiveEffect(activePlayer, opponent);
        activePlayer.updateFirstSkillCooldown();
        System.out.println("\nPlayer " + activePlayer.getName() + " is on turn " + activePlayer.getTurn());
        activePlayer.chooseAction(activePlayer, opponent);

        if (opponent.checkDefeatedCards(opponent, activePlayer)) {
            return true;
        }
        if (activePlayer.checkDefeatedCards(activePlayer, opponent)) {
            return true;
        }
        opponent.checkActiveCard(opponent);
        activePlayer.checkActiveCard(activePlayer);
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CharacterCard[] p1Cards = new CharacterCard[3], p2Cards = new CharacterCard[3];
        Player p1 = new Player(null, p1Cards, null, 0, scanner);
        Player p2 = new Player(null, p2Cards, null, 0, scanner);

        gameRules();
        p1.setName();
        p2.setName();
        p1.createDeck(p1, p1Cards);
        p2.createDeck(p2, p2Cards);
        p1.changeActiveCard(p1);
        p2.changeActiveCard(p2);

        while (true) {
            if (playTurn(p1, p2)) {
                return;
            }
            if (playTurn(p2, p1)) {
                return;
            }
        }
    }
}
