package database2.quizproject.classes;

import java.util.List;

public class Scores {
    
    // fields
    private int scoreId;
    private int userId;
    private int quizId;
    private int points;
    private double time_taken;

    // constrcutors
    public Scores() {}
    public Scores(int scoreId, int userId, int quizId, int points, double time_taken) {
        this.scoreId = scoreId;
        this.userId = userId;
        this.quizId = quizId;
        this.points = points;
        this.time_taken = time_taken;
    }
    // log a score
    public Scores(int userId, int quizId, int points, double time_taken) {
        this.userId = userId;
        this.quizId = quizId;
        this.points = points;
        this.time_taken = time_taken;
    }

    // Getters and Setters methods for all fields

    // userId
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    // quizId
    public int getQuizId() {
        return quizId;
    }
    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    // scoreId
    public int getScoreId() {
        return scoreId;
    }
    public void setScoreId(int scoreId) {
        this.scoreId = scoreId;
    }

    // points
    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }

    // time_taken
    public double getTime() {
        return time_taken;
    }
    public void setTime(double time_taken) {
        this.time_taken = time_taken;
    }

    // prints the contents of a given Scores list
    public static void printList(List<Scores> scores) {
        
        for (Scores s : scores) {
                System.out.println("User ID: " + s.getUserId() + 
                                   ", Quiz ID: " + s.getQuizId() + 
                                   ", Points: " + s.getPoints() + 
                                   ", Time: " + s.getTime());
        }
    }

    // toString
    @Override
    public String toString() {
        String s = "User{ userId: "+userId+", scoreId: "+scoreId+", isQuiz: " +quizId+ ", Points: " +points+ " Time: " +time_taken+
        "}";
        return s;
    }






    
}