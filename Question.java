
/* ENHANCED JAVA QUIZ GAME - FINAL VERSION
 *
         * FEATURES:
        * 1. Fill-in-the-Blank Questions
 * 2. Timer for each question
 * 3. Load questions from JSON file
 * 4. Choose number of questions: 5, 10, 15, or 20
        *
        * FILES:
        * FILE 1: Question.java
 * FILE 2: MCQQuestion.java
 * FILE 3: TrueFalseQuestion.java
 * FILE 4: FillInBlankQuestion.java
 * FILE 5: QuestionFactory.java
 * FILE 6: QuestionLoader.java
 * FILE 7: GameManager.java
 * FILE 8: Main.java
 */


// ================================================================
// FILE 1: Question.java (Interface)
// ================================================================
public interface Question {
    void ask();
    boolean checkAnswer(String userAnswer);
    String getCorrectAnswer();
}

