package CardGame;

import CardGame.CharacterCards.*;
import CardGame.UtilityCards.UtilityCard;
import java.util.Scanner;

public class Player {
    private String name;
    private CharacterCard[] characterCards;
    private UtilityCard[] utilityCards;
    private Scanner scanner = new Scanner(System.in);
    private int activeCard, firstSkillUsedTurn, elementBuffUsedTurn, turn, defeatedCards;

    public Player(String name, CharacterCard[] characterCards, UtilityCard[] utilityCards, int activeCard) {
        this.name = name;
        this.characterCards = characterCards;
        this.utilityCards = utilityCards;
        this.activeCard = activeCard;
    }

    public void chooseAction(Player player, Player opponent) {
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
            chooseAction(player, opponent);
            return;
        }

        switch (action) {
            case 1 -> characterCards[activeCard].normalAttack(player, opponent);
            case 2 -> useFirstSkill(player, opponent);
            case 3 -> useUltimateSkill(player, opponent);
            case 4 -> changeActiveCard(player);
            case 5 -> {
                System.out.println("Utility cards are in development.");
                //player.useUtilityCard(player, opponent);
                chooseAction(player, opponent);
            }
            case 6 -> {
                showDescriptions(player);
                chooseAction(player, opponent);
            }
            case 7 -> {
                showDescriptions(opponent);
                chooseAction(player, opponent);
            }
            default -> {
                System.out.println("\n" + name + " choose a number from 1 to 7.");
                chooseAction(player, opponent);
            }
        }
    }

    private void useFirstSkill(Player player, Player opponent) {
        if (characterCards[activeCard].getIsFirstSkillUsed()) {
            System.out.println("\n" + name + " first skill is on cooldown.");
            chooseAction(player, opponent);
            return;
        }
        characterCards[activeCard].firstSkill(player, opponent);
        firstSkillUsedTurn = turn;
    }

    private void useUltimateSkill(Player player, Player opponent) {
        CharacterCard activeCharacter = characterCards[activeCard];
        if (activeCharacter.getCurrentUltimatePoints() < activeCharacter.getUltimatePoints()) {
            System.out.println("\n" + activeCharacter.getName() + " does not have enough ultimate points.");
            chooseAction(player, opponent);
            return;
        }
        activeCharacter.ultimateSkill(player, opponent);
    }

    public void changeActiveCard(Player player) {
        System.out.println("\n" + name + " choose an active card from 1 to 3:");
        int cardNumber;
        try {
            cardNumber = scanner.nextInt();
        } catch (Exception exception) {
            System.out.println("Only numbers are allowed.");
            scanner.next();
            changeActiveCard(player);
            return;
        }
        if (cardNumber < 1 || cardNumber > 3 || characterCards[cardNumber - 1].getCurrentHealth() <= 0) {
            System.out.println("\n" + name + " choose a living card from 1 to 3.");
            changeActiveCard(player);
            return;
        }
        activeCard = cardNumber - 1;
        System.out.println("\n" + name + " selected " + characterCards[activeCard].getName() + ".");
    }

    public void showDescriptions(Player player) {
        System.out.println("\n 1: Normal attack description");
        System.out.println("2: First skill description");
        System.out.println("3: Ultimate skill description");
        System.out.println("4: Card description");
        System.out.println("5: Utility card description (In development...)");
        switch (scanner.nextInt()) {
            case 1 -> player.characterCards[player.activeCard].normalAttackDescription();
            case 2 -> player.characterCards[player.activeCard].firstSkillDescription();
            case 3 -> player.characterCards[player.activeCard].ultimateSkillDescription();
            case 4 -> chooseCardDescription(player);
            case 5 -> {
                System.out.println("Utility cards are in development.");
                //chooseUtilityCardDescription(player);
                showDescriptions(player);
            } 
            default -> System.out.println("\n" + name + " choose a number from 1 to 5.");
        }
    }

    public void chooseCardDescription(Player player) {
        System.out.println("\n" + name + " choose a card from 1 to 3:");
        int cardNumber = scanner.nextInt();
        if (cardNumber >= 1 && cardNumber <= 3) {
            player.characterCards[cardNumber - 1].characterDescription();
        }
    }

    public void createDeck(Player player, CharacterCard[] characterCards) {
        String[] cardNames = {"Hobobius Maximus", "Tree Person", "Nurse"};
        for (int i = 0; i < characterCards.length; i++) {
            System.out.println("\n" + name + " choose a card for deck slot " + (i + 1) + ": 1 " + cardNames[0] + ", 2 " + cardNames[1] + ", 3 " + cardNames[2]);
            int cardNumber;
            try {
                cardNumber = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Only numbers are allowed.");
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
        if (characterCards[activeCard].getIsFirstSkillUsed()
                && turn - firstSkillUsedTurn >= characterCards[activeCard].getFirstSkillCooldown()) {
            characterCards[activeCard].setIsFirstSkillUsed(false);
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
