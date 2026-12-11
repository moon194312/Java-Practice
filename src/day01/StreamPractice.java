package src.day01;
// import java.lang.reflect.Array;
import java.util.ArrayList;

public class StreamPractice {

    public static void main(String[] args) {

        // 1. ArrayList 생성
        ArrayList<Student> students = new ArrayList<>();

        // 2. Student 객체 5개 추가
        students.add(new Student("2026001", "이가경", 90));
        students.add(new Student("2026002", "김태웅", 87));
        students.add(new Student("2026003", "홍석원", 79));
        students.add(new Student("2026004", "하나코", 65));
        students.add(new Student("2026005", "이애영", 80));

        // 3. Stream으로 평균 점수 계산
        double avg = students.stream()
                .mapToInt(Student::getScore) // mapToInt(): 점수를 정수로 추출
                .average()
                .orElse(0.0);
                
        // 4. 평균 점수 출력
        System.out.println(avg);

        // 5. 80점 이상 학생 필터링 및 출력
        students.stream()
                .filter(student -> student.getScore() >= 80)
                .forEach(student -> System.out.println(student.getStudentInfo()));
    }
}
