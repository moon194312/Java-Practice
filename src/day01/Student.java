package src.day01;

public class Student {

    // 1. 필드 선언
    private String studentId;
    private String name;
    private int score;

    // 2. 생성자
    public Student(String studentId, String name, int score) {
        this.studentId = studentId;
        this.name = name;
        this.score = score;
    }

    // 3. 학생 정보 반환 메서드
    public String getStudentInfo() {
        return "학번: " + studentId
                + ", 이름: " + name
                + ", 점수: " + score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}
