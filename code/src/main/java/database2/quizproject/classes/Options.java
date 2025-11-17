package database2.quizproject.classes;

public class Options {

    // fields
    private int optionId;
    private int questionId;
    private String option_text;
    private boolean is_correct;

    // constructors
    public Options(){}
    public Options(int optionId, int questionId, String option_text, boolean is_correct) {
        this.optionId = optionId;
        this.questionId = questionId;
        this.option_text = option_text;
        this.is_correct = is_correct;
    }
    // for inserting new option without optionId
    public Options(int questionId, String option_text, boolean is_correct) {
        this.questionId = questionId;
        this.option_text = option_text;
        this.is_correct = is_correct;
    }


    // Getters and Setters methods for all fields

    // optionId
    public int getOptionId() {
        return optionId;
    }
    public void setOptionId(int optionId) {
        this.optionId = optionId;
    }

    // questoinId
    public int getQuestionId() {
        return questionId;
    }
    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    // option_text
    public String getOptionText() {
        return option_text;
    }
    public void setOptionText(String option_text) {
        this.option_text = option_text;
    }

    // is_correct
    public boolean getCorrect() {

        return is_correct;
    }
    public void setCorrect(boolean is_correct) {
        this.is_correct = is_correct;
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ is_correct: "+is_correct+", QuestionID: "+questionId+ ", OptionID: "+optionId+ ", Option text: "+option_text+"}";
        return s;
    }



    
    
}
