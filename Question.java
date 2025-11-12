// public class Question {
    
// }

public class Question {
    String questionText;
    String[] options;
    int correctAnswer;
    String explanation;

    public Question(String questionText, String[] options, int correctAnswer, String explanation) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.explanation = explanation;
    }
}

