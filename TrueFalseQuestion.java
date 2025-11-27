// ================================================================
// FILE 3: TrueFalseQuestion.java
// ================================================================
public class TrueFalseQuestion implements Question {
    private String questionText;
    private String correctAnswer;

    public TrueFalseQuestion(String questionText, String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }

    @Override
    public void ask() {
        System.out.println("----------------------------------------");
        System.out.println("True/False: " + questionText);
        System.out.print("Your answer (true/false): ");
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


