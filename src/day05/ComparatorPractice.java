package day05;

import java.util.ArrayList;
import java.util.Comparator;

class Student {

    private String name;
    private int score;

    // TODO 1. 생성자 작성
    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // TODO 2. getName() 작성
    public String getName() {
        return name;
    }

    // TODO 3. getScore() 작성
    public int getScore() {
        return score;
    }
}

public class ComparatorPractice {
    
    public static void main(String[] args) {
        
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("철수", 80));
        students.add(new Student("영희", 95));
        students.add(new Student("민수", 70));

        // 점수 내림차순, 점수가 같으면 이름순으로 정렬
        /*
        students.sort(
            Comparator.comparingInt(Student::getScore)
                .reversed()
                .thenComparing(Student::getName)
        );
        */

        
        // TODO 4. 점수 오름차순 정렬
        students.sort(
            Comparator.comparingInt(Student::getScore)
        );

        System.out.println("=== 점수 오름차순 ===");

        for (Student student : students) {
            System.out.println(
                student.getName() + ": " + student.getScore()
            );
        }

        // TODO 5. 이름 오름차순 정렬
        students.sort(
            Comparator.comparing(Student::getName)
        );

        System.out.println("=== 이름 오름차순 ===");

        for (Student student : students) {
            System.out.println(
                student.getName() + ": " + student.getScore()
            );
        }
    }
}
