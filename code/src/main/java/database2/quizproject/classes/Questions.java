package database2.quizproject.classes;

public class Questions {

    // fields
    private int questionId;
    private String question_text;
    private String question_type;
    private int created_by;

    // constructors
    public Questions(){}

    public Questions(int questionId, String question_text, String question_type, int created_by) {
        this.questionId = questionId;
        this.question_text = question_text;
        this.question_type = question_type;
        this.created_by = created_by;
    }
    // load question constructor
    public Questions(String question_text, String question_type, int created_by) {
        this.question_text = question_text;
        this.question_type = question_type;
        this.created_by = created_by;
    }

    // Getters and Setters methods for all fields

    // questionId
    public int getQuestionId() {
        return questionId;
    }
    public void setQuestionId(int questionId) {
        this.questionId = questionId;
    }

    // question_text
    public String getQuestionText() {
        return question_text;
    }
    public void setQuestionText(String question_text) {
        this.question_text = question_text;
    }

    // question_type
    public String getQuestionType() {
        return question_type;
    }
    public void setQuestionType(String question_type) {
        this.question_type = question_type;
    }


    // createdBy
    public int createdBy() {
        return created_by;
    }
    public void setBy(int created_by) {
        this.created_by = created_by;
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ QuestionID: "+questionId+", Text: "+question_text+", Type:" +question_type+"}";
        return s;
    }

    
}
