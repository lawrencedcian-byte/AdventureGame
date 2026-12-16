import java.util.Random;
import java.util.Scanner;

public class Terminalwordle {
    private static final String[] WORDS = {
        "APPLE", "BRAVE", "CRANE", "DREAM", "EAGLE",
        "FLAME", "GRAPE", "HOUSE", "INPUT", "JOKER",
        "KNIFE", "LEMON", "MOUSE", "NIGHT", "OCEAN",
        "PIANO", "QUEEN", "RIVER", "SNAKE", "TRAIN",
        "UNITY", "VOICE", "WATER", "YOUTH", "ZEBRA"
    };

    private static final int MAX_ATTEMPTS = 6;
    private static final int WORD_LENGTH = 5;

    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        String secret = WORDS[rand.nextInt(WORDS.length)];
        boolean won = false;

        System.out.println("=== TERMINAL WORDLE ===");
        System.out.println("Guess the 5-letter word in " + MAX_ATTEMPTS + " tries.");
        System.out.println("Legend: [X] = Correct spot | (X) = Wrong spot | X = Not in word\n");

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            String guess = "";

            // Input validation loop
            while (true) {
                System.out.print("Attempt " + attempt + "/" + MAX_ATTEMPTS + ": ");
                guess = scanner.nextLine().trim().toUpperCase();

                if (guess.length() == WORD_LENGTH && guess.matches("[A-Z]+")) {
                    break;
                }
                System.out.println("Invalid input. Enter a 5-letter word using only letters.");
            }

            // Print formatted feedback
            System.out.println("Result:      " + evaluateGuess(guess, secret) + "\n");

            if (guess.equals(secret)) {
                System.out.println("You won in " + attempt + " attempts!");
                won = true;
                break;
            }
        }

        if (!won) {
            System.out.println("Out of tries! The secret word was: " + secret);
        }

        scanner.close();
    }

    private static String evaluateGuess(String guess, String secret) {
        String[] result = new String[WORD_LENGTH];
        boolean[] secretUsed = new boolean[WORD_LENGTH];
        boolean[] guessMatched = new boolean[WORD_LENGTH];

        // Pass 1: Find exact matches [X]
        for (int i = 0; i < WORD_LENGTH; i++) {
            if (guess.charAt(i) == secret.charAt(i)) {
                result[i] = "[" + guess.charAt(i) + "]";
                secretUsed[i] = true;
                guessMatched[i] = true;
            }
        }

        // Pass 2: Find misplaced letters (X) or misses X
        for (int i = 0; i < WORD_LENGTH; i++) {
            if (guessMatched[i]) continue;

            char c = guess.charAt(i);
            boolean found = false;

            for (int j = 0; j < WORD_LENGTH; j++) {
                if (!secretUsed[j] && secret.charAt(j) == c) {
                    secretUsed[j] = true;
                    found = true;
                    break;
                }
            }

            result[i] = found ? "(" + c + ")" : " " + c + " ";
        }

        return String.join(" ", result);
    }
}