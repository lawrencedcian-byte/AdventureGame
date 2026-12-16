
import java.util.Random;
import java.util.Scanner;

public class AdventureGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int health = 100;
        int gold = 0;
        int potions = 2;
        int totalRounds = 3;
        boolean gameOver = false;

        System.out.println("================================");
        System.out.println("       DRAGON ADVENTURE");
        System.out.println("================================");
        System.out.println("Welcome, brave adventurer!");
        System.out.println("Your mission is to defeat the dragon!");
        System.out.println();

        for (int round = 1; round <= totalRounds; round++) {

            if (gameOver) {
                break;
            }

            System.out.println("\n========== ROUND " + round + " ==========");
            System.out.println("Health: " + health);
            System.out.println("Gold: " + gold);
            System.out.println("Potions: " + potions);

            System.out.println("\nYou entered a mysterious cave!");

            // Random event
            int event = random.nextInt(3);

            if (event == 0) {
                System.out.println("You found a treasure chest!");
                int reward = random.nextInt(51) + 50;
                gold += reward;
                System.out.println("You received " + reward + " gold!");
            } 
            else if (event == 1) {
                System.out.println("A wild monster suddenly attacked!");
                int damage = random.nextInt(16) + 10;
                health -= damage;
                System.out.println("You lost " + damage + " health!");
            } 
            else {
                System.out.println("You found a healing fountain!");
                health += 20;

                if (health > 100) {
                    health = 100;
                }

                System.out.println("You recovered 20 health!");
            }

            if (health <= 0) {
                gameOver = true;
                break;
            }

            // Player choices
            boolean roundComplete = false;

            while (!roundComplete && !gameOver) {

                System.out.println("\nWhat will you do?");
                System.out.println("1. Attack the dragon");
                System.out.println("2. Defend");
                System.out.println("3. Use health potion");
                System.out.println("4. Run away");
                System.out.print("Choose: ");

                int choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        int playerDamage = random.nextInt(21) + 20;
                        int dragonHealth = 60 + (round * 20);

                        System.out.println("\nYou attacked the dragon!");
                        System.out.println("You dealt " + playerDamage + " damage!");

                        dragonHealth -= playerDamage;

                        if (dragonHealth <= 0) {
                            System.out.println("You defeated the dragon!");

                            int reward = 100 * round;
                            gold += reward;

                            System.out.println("You earned " + reward + " gold!");

                            roundComplete = true;
                        } 
                        else {
                            int dragonDamage = random.nextInt(16) + 10;
                            health -= dragonDamage;

                            System.out.println("The dragon attacked you!");
                            System.out.println("You lost " + dragonDamage + " health!");
                        }
                        break;

                    case 2:
                        System.out.println("\nYou raised your shield!");

                        int blockedDamage = random.nextInt(11) + 5;
                        health -= blockedDamage;

                        System.out.println("You blocked most of the attack!");
                        System.out.println("You only lost " + blockedDamage + " health!");
                        break;

                    case 3:
                        if (potions > 0) {

                            if (health < 100) {
                                potions--;
                                health += 30;

                                if (health > 100) {
                                    health = 100;
                                }

                                System.out.println("\nYou used a health potion!");
                                System.out.println("You recovered 30 health!");
                            } 
                            else {
                                System.out.println("Your health is already full!");
                            }

                        } 
                        else {
                            System.out.println("You have no potions left!");
                        }
                        break;

                    case 4:
                        System.out.println("\nYou escaped from the cave!");
                        health -= 15;
                        System.out.println("You lost 15 health while escaping!");

                        roundComplete = true;
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                        continue;
                }

                if (health <= 0) {
                    health = 0;
                    gameOver = true;
                    System.out.println("\nYou have been defeated!");
                }

                System.out.println("\nCurrent Health: " + health);
                System.out.println("Current Gold: " + gold);
            }
        }

        // Final results
        System.out.println("\n================================");
        System.out.println("          GAME RESULT");
        System.out.println("================================");

        if (gameOver) {
            System.out.println("GAME OVER!");
            System.out.println("You failed to complete your adventure.");
        } 
        else {
            System.out.println("CONGRATULATIONS!");
            System.out.println("You completed your adventure!");
        }

        System.out.println("Final Health: " + health);
        System.out.println("Total Gold: " + gold);
        System.out.println("Remaining Potions: " + potions);

        System.out.println("\nThank you for playing!");
        System.out.println("================================");

        scanner.close();
    }
}
