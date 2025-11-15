package database2.quizproject.classes;

public class Answers {

    // fields
    private int answerId;
    private int questoinId;
    private int optionId;
    private String answer_text;

    // constructors
    public Answers(){}
    public Answers(int answerId, int questoinId, int optionId, String answer_text) {
        this.answerId = answerId;
        this.questoinId = questoinId;
        this.optionId = optionId;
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

    // questoinId
    public int getQuestionId() {
        return questoinId;
    }
    public void setQuestionId(int questoinId) {
        this.questoinId = questoinId;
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
        String s = "User{ AnswerId: "+answerId+", QuestionID: "+questoinId+ ", OptionID: "+optionId+ ", Answer text: "+answer_text+"}";
        return s;
    }





    
}
