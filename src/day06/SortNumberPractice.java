package day06;

import java.util.Arrays;
import java.util.Comparator;

public class SortNumberPractice {

    public static void main(String[] args) {
        
        Integer[] numbers = {15, 3, 27, 8, 10, 1, 20};

        // TODO 1. 숫자를 오름차순으로 정렬하기
        Arrays.sort(numbers);

        // TODO 2. 정렬된 배열 출력하기
        System.out.println(Arrays.toString(numbers));

        // TODO 3. 숫자를 내림차순으로 정렬하기
        Arrays.sort (numbers, Comparator.reverseOrder());

        // TODO 4. 정렬된 배열 다시 출력하기
        System.out.println(Arrays.toString(numbers));

    }
}