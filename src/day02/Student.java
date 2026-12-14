package src.day02;

public class Student extends Person {

    private String studentId;
    private int score;
    
    public Student(String name, String studentId, int score) {
        super(name);
        this.studentId = studentId;
        this.score = score;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getScore(){
        return score;
    }
}
