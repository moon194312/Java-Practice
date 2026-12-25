package day06;

import java.util.ArrayList;
import java.util.Comparator;

class MultiSortStudent {
    private String name;
    private int score;
    private int age;

    public MultiSortStudent(String name, int score, int age) {
        this.name = name;
        this.score = score;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public int getAge() {
        return age;
    }
}

public class MultiSortPractice {
    public static void main(String[] args) {
        
        ArrayList<MultiSortStudent> students = new ArrayList<>();

        students.add(new MultiSortStudent("철수", 80, 22));
        students.add(new MultiSortStudent("영희", 95, 21));
        students.add(new MultiSortStudent("민수", 80, 20));
        students.add(new MultiSortStudent("지수", 95, 23));
        students.add(new MultiSortStudent("유나", 70, 22));
        
        // TODO 1. 점수 내림차순, 이름 오름차순으로 정렬하기
        students.sort(
            Comparator.comparingInt(MultiSortStudent::getScore)
            .reversed()
            .thenComparing(MultiSortStudent::getName)
        );

        // TODO 2. 정렬 결과 출력하기
        for (MultiSortStudent student : students) {
            System.out.println(
                student.getName() + ": " + student.getScore()
            );
        }

        // TODO 3. 점수 내림차순, 점수가 같으면 나이 오름차순 정렬
        students.sort(
            Comparator.comparingInt(MultiSortStudent::getScore)
            .reversed()
            .thenComparingInt(MultiSortStudent::getAge)
        );

        for(MultiSortStudent student : students) {
            System.out.println(
                "이름: " + student.getName() + 
                ", 점수: " + student.getScore() +
                ", 나이: " + student.getAge()
            );
        }
    }
}