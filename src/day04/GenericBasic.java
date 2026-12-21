package day04;

import java.util.ArrayList;

public class GenericBasic {
    public static void main(String[] args) {

        // 1. 문자열만 저장하는 ArrayList 생성
        ArrayList<String> languages = new ArrayList<>();

        // 2. 언어 3개 추가
        languages.add("Java");
        languages.add("Python");
        languages.add("JavaScript");

        // 3. 반복문으로 모든 언어 출력
        for (String language : languages) {
            System.out.println(language);
        }

        // 4. 첫 번째 데이터 가져오기
        String firstLanguage = languages.get(0);

        System.out.println("첫 번째 언어: " + firstLanguage);
    }
}