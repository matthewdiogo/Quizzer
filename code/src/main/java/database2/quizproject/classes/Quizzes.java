package database2.quizproject.classes;

public class Quizzes {

    // fields
    private int quizId;
    private String title;
    private int created_by;

    // constructors
    public Quizzes(int quizId, String title, int created_by) {
        this.quizId = quizId;
        this.title = title;
        this.created_by = created_by;
    }
    // for making a quiz
    public Quizzes(String title, int created_by) {
        this.title = title;
        this.created_by = created_by;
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

    // created_by
    public int getCreatedBy() {
        return created_by;
    }
    public void setCreatedBy(int created_by) {
        this.created_by = created_by;
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ QuizID: "+quizId+", title: "+title+", Created by:" +created_by+"}";
        return s;
    }


    
}
