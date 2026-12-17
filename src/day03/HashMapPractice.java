package src.day03;
import java.util.HashMap;

public class HashMapPractice {
    public static void main (String[] args) {
        HashMap<String, Integer> students = new HashMap<>();

        // 데이터 추가
        students.put("철수", 90);
        students.put("영희", 85);
        students.put("민수", 95);
        
        // 데이터 출력
        System.out.println(students.get("영희"));

        // 데이터 수정
        students.put("철수",100);

        // 데이터 삭제
        students.remove("민수");

        // Key 존재 여부 확인
        System.out.println(students.containsKey("철수"));
    }
}
