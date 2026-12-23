package day05;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Collections;

public class SortBasic {
    public static void main(String[] args) {
        
        // 1. 정수 배열 생성
        int[] numbers = {9, 3, 7, 1, 5};

        // 2. 배열 오름차순 정렬
        Arrays.sort(numbers);

        // 3. 배열 출력
        System.out.println(Arrays.toString(numbers));

        // 4. ArrayList 생성 및 데이터 추가
        ArrayList<Integer> scores = new ArrayList<>();

        scores.add(80);
        scores.add(100);
        scores.add(60);
        scores.add(90);
        scores.add(70);

        // 5. ArrayList 오름차순 정렬
        Collections.sort(scores);

        // 6. ArrayList 출력
        System.out.println(scores);

        // 7. ArrayList 내림차순 정렬
        Collections.sort(scores, Collections.reverseOrder());
        // scores.sort(Collections.reverseOrder());

        // 8. ArrayList 출력
        System.out.println(scores);
    }
}
