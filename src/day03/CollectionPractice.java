package src.day03;
import java.util.ArrayList;

public class CollectionPractice {
    public static void main (String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        // 숫자 추가
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        
        // 두 번째 데이터 출력
        System.out.println(numbers.get(1));

        // 데이터 수정
        numbers.set(2, 35);

        // 데이터 삭제
        numbers.remove(Integer.valueOf(40));

        // 최종 리스트 출력
        for (Integer number : numbers) {
            System.out.println(number);
        }
    }
}
