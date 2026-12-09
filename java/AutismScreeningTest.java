import java.util.Scanner;

/**
 * A simple console-based behavioral screening test.
 * The caregiver answers a few statements about a child's behavior,
 * and the program produces a score and a short report.
 *
 * This is an original, simplified educational demo — NOT a medical
 * diagnostic tool.
 *
 * Compile: javac AutismScreeningTest.java
 * Run:     java AutismScreeningTest
 */
public class AutismScreeningTest {

    static final String[] QUESTIONS = {
        "S/he prefers to do things the same way every time.",
        "S/he finds it easy to read between the lines when someone talks.",
        "S/he enjoys social occasions.",
        "S/he finds it hard to make new friends.",
        "S/he notices small patterns or details in things all the time.",
        "S/he finds it easy to work out what someone is feeling just by looking at their face."
    };

    static final String[] OPTIONS = {
        "Definitely Agree", "Slightly Agree", "Slightly Disagree", "Definitely Disagree"
    };

    // true  -> agreeing with the statement suggests an autistic trait
    // false -> disagreeing with the statement suggests an autistic trait
    static final boolean[] AGREE_INDICATES_TRAIT = {
        true, false, false, true, true, false
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("=====================================");
        System.out.println("   Autism Behavioral Screening Test");
        System.out.println("=====================================");
        System.out.println("Answer each statement about your child.\n");

        for (int i = 0; i < QUESTIONS.length; i++) {
            System.out.println("Q" + (i + 1) + ": " + QUESTIONS[i]);
            for (int j = 0; j < OPTIONS.length; j++) {
                System.out.println("  " + (j + 1) + ". " + OPTIONS[j]);
            }
            int choice = readChoice(sc);
            score += scoreAnswer(choice, AGREE_INDICATES_TRAIT[i]);
            System.out.println();
        }

        printReport(score);
        sc.close();
    }

    /** Reads a valid choice (1-4) from the user, re-prompting on bad input. */
    static int readChoice(Scanner sc) {
        int choice = -1;
        while (choice < 1 || choice > 4) {
            System.out.print("Your answer (1-4): ");
            String line = sc.nextLine().trim();
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                choice = -1;
            }
            if (choice < 1 || choice > 4) {
                System.out.println("Please enter a number between 1 and 4.");
            }
        }
        return choice;
    }

    /**
     * "Definitely" answers count more than "Slightly" answers.
     * Returns 0 if the answer does NOT point toward a trait.
     */
    static int scoreAnswer(int choice, boolean agreeIndicatesTrait) {
        boolean isAgree = (choice == 1 || choice == 2);
        boolean isDefinite = (choice == 1 || choice == 4);

        boolean indicatesTrait = (agreeIndicatesTrait == isAgree);
        if (!indicatesTrait) {
            return 0;
        }
        return isDefinite ? 2 : 1;
    }

    static void printReport(int score) {
        int maxScore = QUESTIONS.length * 2;
        double percent = (double) score / maxScore;

        String caseText;
        String advice;

        if (percent >= 0.6) {
            caseText = "Your responses show a significant number of autistic traits.";
            advice = "Consider practicing social and communication activities, and " +
                      "book a full examination with a developmental specialist.";
        } else if (percent >= 0.3) {
            caseText = "Your responses show some autistic traits, but not a strong indication.";
            advice = "Try structured routines and simple social games, and consider " +
                      "re-taking this test again in a few weeks.";
        } else {
            caseText = "Your responses do not show significant autistic traits.";
            advice = "No specific action needed right now. Continue supporting general " +
                      "development through play and communication.";
        }

        System.out.println("=====================================");
        System.out.println("               REPORT");
        System.out.println("=====================================");
        System.out.println("Score : " + score + " / " + maxScore);
        System.out.println("Case  : " + caseText);
        System.out.println("Advice: " + advice);
        System.out.println("=====================================");
    }
}
