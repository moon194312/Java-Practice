package day05;

import java.util.ArrayList;
import java.util.Collections;


class Student implements Comparable<Student> {
    
    private String name;
    private int score;

    // TODO 1. 생성자 작성
    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // TODO 2. compareTo() 작성
    // 점수 기준 오름차순 정렬
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.score, other.score);
    }

    // 점수 기준 내림차순 정렬
    /*
    @Override
    public int compareTo(Student other) {
        return Integer.compare(other.score, this.score);
    }
    */

    // TODO 3. 학생 정보 출력 메서드 작성
    public String getStudentInfo() {
        return "이름: " + name +
               ", 점수: " + score;
    }
}

public class ComparablePractice {
    
    public static void main(String[] args) {
        
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("철수", 80));
        students.add(new Student("영희", 95));
        students.add(new Student("민수", 70));

        // TODO 4. 학생 정렬
        Collections.sort(students);

        /*
        // 내림차순 정렬
        Collections.sort(students, Collections.reverseOrder());

        // 또는

        Collections.sort(students);
        Collections.reverse(students);
        */


        // TODO 5. 학생 정보 출력
        for (Student student : students) {
            System.out.println(student.getStudentInfo());
        }
    }
}
