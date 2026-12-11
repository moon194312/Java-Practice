package src.day01;
import java.util.HashMap;
import java.util.Map;

public class StudentManager {
    public static void main(String[] args) {
        // 1. HashMap 생성
        Map<String, Student> students = new HashMap<>();

        // 2. Student 객체 5개 생성
        // 3. HashMap에 학생 저장
        students.put("2026001", new Student("2026001", "이가경", 90));
        students.put("2026002", new Student("2026002", "김태웅", 87));
        students.put("2026003", new Student("2026003", "홍석원", 79));
        students.put("2026004", new Student("2026004", "하나코", 65));
        students.put("2026005", new Student("2026005", "이애영", 80));
        
        // 4. 학번으로 학생 검색
        Student found = students.get("2026001");

        // 5. 검색 결과 출력
        if (found != null) {
            System.out.println(found.getStudentInfo());
        } else {
            System.out.println("학생정보를 찾을 수 없습니다.");
        }   
    }
}
