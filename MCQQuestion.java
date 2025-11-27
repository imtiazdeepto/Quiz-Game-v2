
// ================================================================
// FILE 2: MCQQuestion.java
// ================================================================
public class MCQQuestion implements Question {
    private String questionText;
    private String correctAnswer;
    private String optionA, optionB, optionC, optionD;

    public MCQQuestion(String questionText, String optionA, String optionB,
                       String optionC, String optionD, String correctAnswer) {
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }

    @Override
    public void ask() {
        System.out.println("----------------------------------------");
        System.out.println("MCQ: " + questionText);
        System.out.println("A) " + optionA);
        System.out.println("B) " + optionB);
        System.out.println("C) " + optionC);
        System.out.println("D) " + optionD);
        System.out.print("Your answer (A/B/C/D): ");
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

