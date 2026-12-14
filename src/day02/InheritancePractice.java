package src.day02;

public class InheritancePractice {

    public static void main(String[] args) {

        // 1. Student 객체 생성 
        Student student = new Student("이가경", "2026001", 90);

        // 2. 이름 출력
        System.out.println(student.getName());

        // 3. 학번 출력
        System.out.println(student.getStudentId());

        // 4. 점수 출력
        System.out.println(student.getScore());
    }
}
