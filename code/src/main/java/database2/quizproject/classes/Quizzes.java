package database2.quizproject.classes;

public class Quizzes {

    // fields
    private int quizId;
    private String title;
    private int createdBy;

    // constructors
    public Quizzes(){}
    public Quizzes(int quizId, String title, int createdBy) {
        this.quizId = quizId;
        this.title = title;
        this.createdBy = createdBy;
    }

    // Getters and Setters methods for all fields

    // quizId
    public int getQuizId() {
        return quizId;
    }
    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    // title
    public String getTitle() {
        return title; 
    }
    public void setTitle(String title) {
        this.title = title;
    }

    // createdBy
    public int getCreatedby() {
        return createdBy;
    }
    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ QuizID: "+quizId+", title: "+title+", Created by:" +createdBy+"}";
        return s;
    }


    
}
