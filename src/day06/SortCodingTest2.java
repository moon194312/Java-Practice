package day06;

import java.util.Arrays;
import java.util.Comparator;

public class SortCodingTest2 {
    public static void main(String[] args) {
        
        Integer[] numbers = {-5, 3, -2, 8, -1, 2, 0};

        // TODO 1. 절댓값 기준으로 오름차순 정렬하기
        // TODO 2. 절댓값이 같다면 실제 숫자 기준 오름차순 정렬하기
        Arrays.sort(
            numbers,
            Comparator.comparingInt((Integer n) -> Math.abs(n))
                      .thenComparingInt(n -> n)
        );

        // TODO 3. 정렬된 배열 출력하기
        System.out.println(Arrays.toString(numbers));

    }
}
