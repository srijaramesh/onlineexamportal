import java.io.*;
import java.util.*;

public class OnlineExam {
    static List<Question> questions = new ArrayList<>();
    static Map<Question, Integer> userAnswers = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        loadQuestions(); // Load all questions from file

        System.out.println("\n===== Welcome to Online Exam Portal =====");
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = new User(username, password);
        if (user.login(username, password)) {
            System.out.println("\nLogin successful! Starting exam...\n");
            startExam(sc);
            showResults();
        } else {
            System.out.println("Invalid username or password!");
        }

        sc.close();
    }

    // Load questions from questions.txt file
    private static void loadQuestions() {
        try {
            File file = new File("questions.txt");
            if (!file.exists()) {
                System.out.println(" questions.txt file not found!");
                return;
            }

            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                String questionText = fileScanner.nextLine();
                if (questionText.trim().isEmpty()) continue;

                String[] options = new String[4];
                for (int i = 0; i < 4; i++) {
                    if (fileScanner.hasNextLine())
                        options[i] = fileScanner.nextLine();
                }

                int correct = Integer.parseInt(fileScanner.nextLine().trim());
                String explanation = fileScanner.nextLine();

                questions.add(new Question(questionText, options, correct, explanation));
                if (fileScanner.hasNextLine()) fileScanner.nextLine(); // skip blank line
            }
            fileScanner.close();
            System.out.println(" Questions loaded successfully!\n");

        } catch (Exception e) {
            System.out.println(" Error reading questions: " + e.getMessage());
        }
    }

    // Conduct exam
    private static void startExam(Scanner sc) {
        int qNum = 1;
        for (Question q : questions) {
            System.out.println("Q" + qNum + ". " + q.questionText);
            for (int i = 0; i < 4; i++) {
                System.out.println((i + 1) + ". " + q.options[i]);
            }

            int ans = 0;
            while (true) {
                System.out.print("Enter your answer (1-4): ");
                try {
                    ans = Integer.parseInt(sc.nextLine());
                    if (ans >= 1 && ans <= 4) break;
                    else System.out.println(" Please enter a valid option (1–4).");
                } catch (NumberFormatException e) {
                    System.out.println(" Please enter numbers only!");
                }
            }

            userAnswers.put(q, ans);
            System.out.println();
            qNum++;
        }
    }

    // Display final results and feedback
    private static void showResults() {
        int correct = 0;
        int qNum = 1;

        System.out.println("\n===== Exam Report =====");
        for (Question q : questions) {
            int userAns = userAnswers.get(q);
            System.out.println("\nQ" + qNum + ". " + q.questionText);
            System.out.println("Your answer: " + q.options[userAns - 1]);
            System.out.println("Correct answer: " + q.options[q.correctAnswer - 1]);

            if (userAns == q.correctAnswer) {
                System.out.println(" Correct!");
                correct++;
            } else {
                System.out.println(" Wrong!");
            }

            System.out.println("Explanation: " + q.explanation);
            qNum++;
        }

        System.out.println("\n==============================");
        System.out.println(" Total Score: " + correct + " / " + questions.size());
        System.out.println("==============================");
    }
}
