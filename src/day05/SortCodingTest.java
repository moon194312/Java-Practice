package day05;

import java.util.ArrayList;
import java.util.Comparator;

class CodingStudent {
    private String name;
    private int score;

    public CodingStudent(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}

public class SortCodingTest {

    public static void main(String[] args) {
        
        ArrayList<CodingStudent> students = new ArrayList<>();

        students.add(new CodingStudent("철수", 80));
        students.add(new CodingStudent("영희", 95));
        students.add(new CodingStudent("민수", 80));
        students.add(new CodingStudent("지수", 95));
        students.add(new CodingStudent("유니", 70));

        // TODO 1. 점수 내림차순, 이름 오름차순 정렬
        students.sort(
            Comparator.comparingInt(CodingStudent::getScore)
            .reversed()
            .thenComparing(CodingStudent::getName)
        );

        // TODO 2. 정렬된 학생 정보 출력
        for(CodingStudent student : students) {
            System.out.println(
                student.getName() + ": " + student.getScore()
            );
        }        
    }
    
}
