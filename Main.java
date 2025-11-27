// ================================================================
// FILE 8: Main.java (Entry Point)
// ================================================================
public class Main {
    public static void main(String[] args) {
//        System.out.println("\n============================================");
//        System.out.println("       JAVA QUIZ GAME v3.0");
//        System.out.println("============================================");
//        System.out.println("  Features:");
//        System.out.println("  - Load from JSON file");
//        System.out.println("  - Fill in the Blank questions");
//        System.out.println("  - Choose question count (5/10/15/20)");
//        System.out.println("============================================");

        GameManager gameManager = GameManager.getInstance();
        gameManager.loadQuestions();
        gameManager.startGame();
    }
}