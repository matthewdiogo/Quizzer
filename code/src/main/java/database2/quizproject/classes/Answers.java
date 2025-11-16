package database2.quizproject.classes;

public class Answers {

    // fields
    private int answerId;
    private int questionId;
    private int optionId;
    private String answer_text;

    // constructors
    public Answers(){}
    public Answers(int answerId, int questionId, int optionId, String answer_text) {
        this.answerId = answerId;
        this.questionId = questionId;
        this.optionId = optionId;
        this.answer_text = answer_text;
    }
    // for insert with options
    public Answers(int questionId, int optionId, String answer_text) {
        this.questionId = questionId;
        this.optionId = optionId;
        this.answer_text = answer_text;
    }
    // for short answer insert
    public Answers(int questionId, String answer_text) {
        this.questionId = questionId;
        this.answer_text = answer_text;
    }


    // Getters and Setters methods for all fields

    // answerId
    public int getAnswerId() {
        return answerId;
    }
    public void setAnswerId(int answerId) {
        this.answerId = answerId;
    }

    // questionId
    public int getQuestionId() {
        return questionId;
    }
    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    // optionId
    public int getOptionId() {
        return optionId;
    }
    public void setOptionId(int optionId) {
        this.optionId = optionId;
    }

    // answer_text
    public String getAnswer() {
        return answer_text;
    }
    public void setAnswer(String answer_text) {
        this.answer_text = answer_text;
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ AnswerId: "+answerId+", QuestionID: "+questionId+ ", OptionID: "+optionId+ ", Answer text: "+answer_text+"}";
        return s;
    }





    
}
