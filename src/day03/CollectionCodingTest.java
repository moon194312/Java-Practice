package src.day03;
import java.util.HashSet;

public class CollectionCodingTest {
    public static void main (String[] args) {
        int[] numArr = {1, 2, 3, 2, 4, 1, 5};

        HashSet<Integer> numbers = new HashSet<>();
        for (int number : numArr) {
            numbers.add(number);
        }
        /* 
        HashSet<Integer> numbers = new HashSet<>(
            Arrays.asList(1, 2, 3, 2, 4, 1, 5)
        );
        */

        System.out.println("데이터 개수: " + numbers.size());
        System.out.println("숫자 3 존재 여부: " + numbers.contains(3));
    }
}
