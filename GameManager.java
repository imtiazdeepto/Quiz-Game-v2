// ================================================================
// FILE 7: GameManager.java (SINGLETON PATTERN - Enhanced)
// ================================================================
import java.util.*;

public class GameManager {
    private static GameManager instance;

    private List<Question> mcqQuestions = new ArrayList<>();
    private List<Question> trueFalseQuestions = new ArrayList<>();
    private List<Question> fillInBlankQuestions = new ArrayList<>();

    private Scanner scanner;

    private GameManager() {
        scanner = new Scanner(System.in);
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    // Load questions from JSON file
    public void loadQuestions() {
        System.out.println("\n📂 Loading questions from JSON file...");

        // OPTION 1: File in same folder (recommended)
        Map<String, List<Question>> loadedQuestions =
                QuestionLoader.loadFromFile("questions.json");

        // OPTION 2: Full path with forward slashes
        // Map<String, List<Question>> loadedQuestions =
        //     QuestionLoader.loadFromFile("F:/Java/withfeature/questions.json");

        // OPTION 3: Full path with escaped backslashes
        // Map<String, List<Question>> loadedQuestions =
        //     QuestionLoader.loadFromFile("F:\\Java\\withfeature\\questions.json");

        mcqQuestions = loadedQuestions.get("MCQ");
        trueFalseQuestions = loadedQuestions.get("TrueFalse");
        fillInBlankQuestions = loadedQuestions.get("FillInBlank");

        if (mcqQuestions.isEmpty() && trueFalseQuestions.isEmpty() && fillInBlankQuestions.isEmpty()) {
            System.out.println("\n⚠️  No questions loaded! Please check your questions.json file.");
            System.out.println("Exiting...");
            System.exit(0);
        }
    }

    public void startGame() {
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    selectAndRunQuiz(mcqQuestions, "MCQ");
                    break;
                case "2":
                    selectAndRunQuiz(trueFalseQuestions, "TRUE/FALSE");
                    break;
                case "3":
                    selectAndRunQuiz(fillInBlankQuestions, "FILL IN THE BLANK");
                    break;
                case "4":
                    System.out.println("\n============================================");
                    System.out.println("     Thank you for playing!");
                    System.out.println("     Keep practicing Java!");
                    System.out.println("============================================\n");
                    running = false;
                    break;
                default:
                    System.out.println("\n⚠️  Invalid choice! Please enter 1-4.\n");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n============================================");
        System.out.println("       JAVA QUIZ GAME - MAIN MENU         ");
        System.out.println("============================================");
        System.out.println("  1. MCQ Quiz");
        System.out.println("  2. True/False Quiz");
        System.out.println("  3. Fill in the Blank Quiz");
        System.out.println("  4. Exit");
        System.out.println("============================================");
        System.out.print("\nEnter your choice (1/2/3/4): ");
    }

    // NEW: Select number of questions and run quiz
    private void selectAndRunQuiz(List<Question> allQuestions, String quizType) {
        if (allQuestions.isEmpty()) {
            System.out.println("\n⚠️  No questions available for " + quizType + " quiz!");
            System.out.println("Press Enter to return to menu...");
            scanner.nextLine();
            return;
        }

        // Ask how many questions
        System.out.println("\n════════════════════════════════════");
        System.out.println("  " + quizType + " QUIZ");
        System.out.println("  Total available: " + allQuestions.size());
        System.out.println("════════════════════════════════════");
        System.out.println("  How many questions do you want?");
        System.out.println("────────────────────────────────────");
        System.out.println("  [1] 5 questions");
        System.out.println("  [2] 10 questions");
        System.out.println("  [3] 15 questions");
        System.out.println("  [4] 20 questions");
        System.out.println("  [5] All questions (" + allQuestions.size() + ")");
        System.out.println("════════════════════════════════════");
        System.out.print("Enter your choice (1-5): ");

        String numChoice = scanner.nextLine().trim();
        int numQuestions;

        switch (numChoice) {
            case "1": numQuestions = 5; break;
            case "2": numQuestions = 10; break;
            case "3": numQuestions = 15; break;
            case "4": numQuestions = 20; break;
            case "5": numQuestions = allQuestions.size(); break;
            default:
                System.out.println("\n⚠️  Invalid choice! Returning to menu...");
                try { Thread.sleep(1500); } catch (InterruptedException e) {}
                return;
        }

        // Check if enough questions available
        if (numQuestions > allQuestions.size()) {
            System.out.println("\n⚠️  Only " + allQuestions.size() + " questions available!");
            System.out.println("Using all " + allQuestions.size() + " questions...");
            numQuestions = allQuestions.size();
            try { Thread.sleep(2000); } catch (InterruptedException e) {}
        }

        // Randomly select questions
        List<Question> selectedQuestions = selectRandomQuestions(allQuestions, numQuestions);

        // Run the quiz
        runQuiz(selectedQuestions, quizType);
    }

    // NEW: Randomly select questions from the pool
    private List<Question> selectRandomQuestions(List<Question> allQuestions, int count) {
        List<Question> shuffled = new ArrayList<>(allQuestions);
        Collections.shuffle(shuffled);
        return shuffled.subList(0, Math.min(count, shuffled.size()));
    }

    // Run quiz with selected questions
    private void runQuiz(List<Question> questions, String quizType) {
        int score = 0;

        System.out.println("\n========================================");
        System.out.println("  " + quizType + " QUIZ STARTING!");
        System.out.println("========================================");
        System.out.println("  Total questions: " + questions.size());
        System.out.println("  Good Luck!");
        System.out.println("========================================");
        System.out.println("\nPress Enter to start...");
        scanner.nextLine();

        for (int i = 0; i < questions.size(); i++) {
            System.out.println("\n----------------------------------------");
            System.out.println("  Question " + (i + 1) + " of " + questions.size());
            System.out.println("----------------------------------------");

            Question q = questions.get(i);
            q.ask();

            String userAnswer = scanner.nextLine();

            if (q.checkAnswer(userAnswer)) {
                System.out.println("\n✓ CORRECT! Well done!");
                score++;
            } else {
                System.out.println("\n✗ WRONG!");
                System.out.println("Correct answer: " + q.getCorrectAnswer());
            }

            System.out.println("Current score: " + score + "/" + (i + 1));
        }

        displayResults(score, questions.size(), quizType);
    }

    private void displayResults(int score, int total, String quizType) {
        double percentage = (score * 100.0) / total;

        System.out.println("\n\n============================================");
        System.out.println("          QUIZ COMPLETED!");
        System.out.println("============================================");
        System.out.println("  Quiz Type    : " + quizType);
        System.out.println("  Score        : " + score + " / " + total);
        System.out.printf("  Percentage   : %.1f%%\n", percentage);
        System.out.println("============================================");

        if (percentage >= 80) {
            System.out.println("  Grade        : EXCELLENT!");
        } else if (percentage >= 60) {
            System.out.println("  Grade        : GOOD");
        } else if (percentage >= 40) {
            System.out.println("  Grade        : AVERAGE");
        } else {
            System.out.println("  Grade        : NEEDS IMPROVEMENT");
        }

        System.out.println("============================================");

        System.out.println("\nPress Enter to return to Main Menu...");
        scanner.nextLine();
    }
}
