package src.day03;
import java.util.HashSet;

public class HashSetPractice {
    public static void main (String[] args) {
        HashSet<Integer> numbers = new HashSet<>();

        // 데이터 추가
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);

        // 전체 데이터 출력
        for (Integer number : numbers) {
            System.out.println(number);
        }

        // 데이터 개수 출력
        System.out.println(numbers.size());

        // 숫자 20 존재여부 확인
        System.out.println(numbers.contains(20));

        // 숫자 30 삭제
        numbers.remove(30);

        // 최종 데이터 출력
        for (Integer number : numbers) {
            System.out.println(number);
        }
    }
    
}
