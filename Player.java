package CardGame;

import CardGame.CharacterCards.*;
import CardGame.UtilityCards.UtilityCard;
import java.util.Scanner;

public class Player {
    private String name;
    private final CharacterCard[] characterCards;
    private final UtilityCard[] utilityCards;
    private final Scanner scanner;
    private int activeCard, elementBuffUsedTurn, turn, defeatedCards;

    public Player(String name, CharacterCard[] characterCards, UtilityCard[] utilityCards, int activeCard, Scanner scanner) {
        this.name = name;
        this.characterCards = characterCards;
        this.utilityCards = utilityCards;
        this.activeCard = activeCard;
        this.scanner = scanner;
    }

    public Player(String name, CharacterCard[] characterCards, UtilityCard[] utilityCards, int activeCard) {
        this(name, characterCards, utilityCards, activeCard, new Scanner(System.in));
    }

    public void chooseAction(Player player, Player opponent) {
        while (true) {
            System.out.println("\n" + name + " choose an action: ");
            System.out.println("1: Normal attack");
            System.out.println("2: First skill");
            System.out.println("3: Ultimate skill");
            System.out.println("4: Change active card");
            System.out.println("5: Use utility card (in development)");
            System.out.println("6: Select description");
            System.out.println("7: Opponent card descriptions");
            int action;
            try {
                action = scanner.nextInt();
            } catch (Exception exception) {
                System.out.println("Only numbers are allowed.");
                scanner.next();
                continue;
            }

            switch (action) {
                case 1 -> {
                    if (characterCards[activeCard].normalAttack(player, opponent)) {
                        return;
                    }
                }
                case 2 -> {
                    if (useFirstSkill(player, opponent)) {
                        return;
                    }
                }
                case 3 -> {
                    if (useUltimateSkill(player, opponent)) {
                        return;
                    }
                }
                case 4 -> {
                    changeActiveCard(player);
                    return;
                }
                case 5 -> {
                    System.out.println("Utility cards are in development.");
                    //player.useUtilityCard(player, opponent);
                }
                case 6 -> showDescriptions(player);
                case 7 -> showDescriptions(opponent);
                default -> System.out.println("\n" + name + " choose a number from 1 to 7.");
            }
        }
    }

    private boolean useFirstSkill(Player player, Player opponent) {
        CharacterCard activeCharacter = characterCards[activeCard];
        if (activeCharacter.getIsFirstSkillUsed()) {
            System.out.println("\n" + name + " first skill is on cooldown.");
            return false;
        }
        if (activeCharacter.firstSkill(player, opponent)) {
            activeCharacter.setFirstSkillUsedTurn(turn);
            return true;
        }
        return false;
    }

    private boolean useUltimateSkill(Player player, Player opponent) {
        CharacterCard activeCharacter = characterCards[activeCard];
        if (activeCharacter.getCurrentUltimatePoints() < activeCharacter.getUltimatePoints()) {
            System.out.println("\n" + activeCharacter.getName() + " does not have enough ultimate points.");
            return false;
        }
        return activeCharacter.ultimateSkill(player, opponent);
    }

    public void changeActiveCard(Player player) {
        while (true) {
            System.out.println("\n" + name + " choose an active card from 1 to 3:");
            int cardNumber;
            try {
                cardNumber = scanner.nextInt();
            } catch (Exception exception) {
                System.out.println("Only numbers are allowed.");
                scanner.next();
                continue;
            }
            if (cardNumber < 1 || cardNumber > 3 || characterCards[cardNumber - 1].getCurrentHealth() <= 0) {
                System.out.println("\n" + name + " choose a living card from 1 to 3.");
                continue;
            }
            activeCard = cardNumber - 1;
            System.out.println("\n" + name + " selected " + characterCards[activeCard].getName() + ".");
            return;
        }
    }

    public void showDescriptions(Player player) {
        while (true) {
            System.out.println("\n1: Normal attack description");
            System.out.println("2: First skill description");
            System.out.println("3: Ultimate skill description");
            System.out.println("4: Card description");
            System.out.println("5: Utility card description (In development...)");
            int choice;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Only numbers are allowed.");
                scanner.next();
                continue;
            }
            switch (choice) {
                case 1 -> {
                    player.characterCards[player.activeCard].normalAttackDescription();
                    return;
                }
                case 2 -> {
                    player.characterCards[player.activeCard].firstSkillDescription();
                    return;
                }
                case 3 -> {
                    player.characterCards[player.activeCard].ultimateSkillDescription();
                    return;
                }
                case 4 -> {
                    chooseCardDescription(player);
                    return;
                }
                case 5 -> {
                    System.out.println("Utility cards are in development.");
                    //chooseUtilityCardDescription(player);
                }
                default -> {
                    System.out.println("\n" + name + " choose a number from 1 to 5.");
                    return;
                }
            }
        }
    }

    public void chooseCardDescription(Player player) {
        System.out.println("\n" + name + " choose a card from 1 to 3:");
        int cardNumber;
        try {
            cardNumber = scanner.nextInt();
        } catch (Exception e) {
            System.out.println("Only numbers are allowed.");
            scanner.next();
            return;
        }
        if (cardNumber >= 1 && cardNumber <= 3) {
            player.characterCards[cardNumber - 1].characterDescription();
        }
    }

    public void createDeck(Player player, CharacterCard[] characterCards) {
        String[] cardNames = {"Hobobius Maximus", "BaumMensch", "Krankenschwester"};
        for (int i = 0; i < characterCards.length; i++) {
            System.out.println("\n" + name + " choose a card for deck slot " + (i + 1) + ": 1 " + cardNames[0] + ", 2 " + cardNames[1] + ", 3 " + cardNames[2]);
            int cardNumber;
            try {
                cardNumber = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Only numbers are allowed.");
                scanner.next();
                i--;
                continue;
            }
            if (cardNumber < 1 || cardNumber > 3) {
                System.out.println("Please choose a number from 1 to 3.");
                i--;
                continue;
            }
            characterCards[i] = switch (cardNumber) {
                case 1 -> new HobobiusMaximus();
                case 2 -> new BaumMensch();
                default -> new Krankenschwester();
            };
            for (int j = 0; j < i; j++) {
                if (characterCards[i].getCardClass().equals(characterCards[j].getCardClass())) {
                    System.out.println("That card " + characterCards[i].getCardClass() + " is already in your deck.");
                    characterCards[i] = null;
                    i--;
                    break;
                }
            }
        }
    }

    public boolean checkDefeatedCards(Player player, Player opponent) {
        defeatedCards = 0;
        for (CharacterCard card : characterCards) {
            if (card.getCurrentHealth() <= 0) {
                defeatedCards++;
            }
        }
        if (defeatedCards == characterCards.length) {
            System.out.println(player.name + " has lost. " + opponent.name + " has won.");
            return true;
        }
        return false;
    }

    public void checkActiveCard(Player player) {
        if (characterCards[activeCard].getCurrentHealth() <= 0) {
            System.out.println(characterCards[activeCard].getName() + " was defeated.");
            changeActiveCard(player);
        }
    }

    public void updateFirstSkillCooldown() {
        for (CharacterCard card : characterCards) {
            if (card.getIsFirstSkillUsed()
                    && turn - card.getFirstSkillUsedTurn() >= card.getFirstSkillCooldown()) {
                card.setIsFirstSkillUsed(false);
            }
        }
    }

    public void processStatusEffects() {
        for (CharacterCard characterCard : characterCards) {
            characterCard.processStatusEffects();
        }
    }

    public String getName() {
        return name;
    }

    public void setName() {
        System.out.println("Enter player name:");
        name = scanner.nextLine();
    }

    public CharacterCard[] getCharacterCards() {
        return characterCards;
    }

    public UtilityCard[] getUtilityCards() {
        return utilityCards;
    }

    public int getActiveCard() {
        return activeCard;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public int getElementBuffUsedTurn() {
        return elementBuffUsedTurn;
    }

    public void setElementBuffUsedTurn(int elementBuffUsedTurn) {
        this.elementBuffUsedTurn = elementBuffUsedTurn;
    }

    public Scanner getScanner() {
        return scanner;
    }
}
