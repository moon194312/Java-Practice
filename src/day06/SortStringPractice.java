package day06;

import java.util.Arrays;
import java.util.Comparator;

public class SortStringPractice {

    public static void main(String[] args) {
        
        String[] names = {"Python", "Java", "C", "JavaScript", "Kotlin"};

        // TODO 1. 문자열을 오름차순으로 정렬하기
        // 유니코드 값을 기준으로 비교
        Arrays.sort(names);

        // TODO 2. 정렬된 배열 출력하기
        System.out.println(Arrays.toString(names));

        // TODO 3. 문자열을 내림차순으로 정렬하기
        Arrays.sort(names, Comparator.reverseOrder());

        // TODO 4. 정렬된 배열 다시 출력하기
        System.out.println(Arrays.toString(names));

    }
}