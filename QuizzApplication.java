import java.util.*;

public class QuizApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "Which language runs on JVM?",
            "Which keyword creates an object?",
            "Which collection stores unique elements?",
            "Which concept supports code reuse?",
            "Which keyword handles exceptions?"
        };

        String[][] options = {
            {"1. Java", "2. Python", "3. C", "4. HTML"},
            {"1. class", "2. new", "3. static", "4. void"},
            {"1. List", "2. ArrayList", "3. Set", "4. Queue"},
            {"1. Inheritance", "2. Loop", "3. Variable", "4. Operator"},
            {"1. try", "2. final", "3. import", "4. package"}
        };

        int[] answers = {1, 2, 3, 1, 1};

        int score = 0;

        System.out.println("===== JAVA QUIZ =====");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQ" + (i + 1) + ". " + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (1-4): ");
            int choice = sc.nextInt();

            if (choice == answers[i]) {
                System.out.println("Correct answer!");
                score++;
            } else {
                System.out.println("Incorrect answer.");
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " +
            (questions.length - score));

        System.out.println("Percentage: " +
            (score * 100.0 / questions.length) + "%");

        sc.close();
    }
}
