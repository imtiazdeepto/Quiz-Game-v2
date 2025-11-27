
// ================================================================
// FILE 5: QuestionFactory.java (FACTORY PATTERN)
// ================================================================
public class QuestionFactory {

    public static Question createMCQ(String questionText, String optionA,
                                     String optionB, String optionC, String optionD, String correctAnswer) {
        return new MCQQuestion(questionText, optionA, optionB, optionC, optionD, correctAnswer);
    }

    public static Question createTrueFalse(String questionText, String correctAnswer) {
        return new TrueFalseQuestion(questionText, correctAnswer);
    }

    public static Question createFillInBlank(String questionText, String correctAnswer) {
        return new FillInBlankQuestion(questionText, correctAnswer);
    }
}
