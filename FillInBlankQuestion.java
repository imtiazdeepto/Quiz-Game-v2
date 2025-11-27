
// ================================================================
// FILE 4: FillInBlankQuestion.java
// ================================================================
public class FillInBlankQuestion implements Question {
    private String questionText;
    private String correctAnswer;

    public FillInBlankQuestion(String questionText, String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }

    @Override
    public void ask() {
        System.out.println("----------------------------------------");
        System.out.println("Fill in the Blank: " + questionText);
        System.out.print("Your answer: ");
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        if (userAnswer == null) return false;
        return correctAnswer.equalsIgnoreCase(userAnswer.trim());
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }
}

