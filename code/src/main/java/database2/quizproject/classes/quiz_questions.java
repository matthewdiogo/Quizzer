package database2.quizproject.classes;

public class quiz_questions {

    // fields
    private int quiz_question_id;
    private int quizId;
    private int question_id;

    // constructors
    public quiz_questions(){}
    public quiz_questions(int quiz_question_id, int quizId, int question_id) {
        this.quiz_question_id = quiz_question_id;
        this.quizId = quizId;
        this.question_id = question_id;
    }

    // Getters and Setters methods for all fields


    // quiz_questionId
    public int getQQId() {
        return quiz_question_id;
    }
    public void setQQId(int quiz_question_id) {
        this.quiz_question_id = quiz_question_id;
    }

    // quizId
    public int getQuizId() {
        return quizId;
    }
    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    // questionId
    public int getQuestionId() {
        return question_id;
    }
    public void setQuestionId(int question_id) {
        this.question_id = question_id;
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ QuizID: "+quizId+", QuestionID: "+question_id+"}";
        return s;
    }



}