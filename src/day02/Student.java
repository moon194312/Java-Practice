package src.day02;

public class Student extends Person {

    private String studentId;
    private int score;
    
    public Student(String name, String studentId, int score) {
        super(name);
        this.studentId = studentId;
        setScore(score);
    }

    public String getStudentId() {
        return studentId;
    }

    public int getScore(){
        return score;
    }

    public void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("점수는 0~100 사이여야 합니다.");
        }
        this.score = score;
    }
}
