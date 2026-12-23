package day05;

import java.util.ArrayList;
import java.util.Collections;


class ComparableStudent implements Comparable<ComparableStudent> {
    
    private String name;
    private int score;

    // TODO 1. 생성자 작성
    public ComparableStudent(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // TODO 2. compareTo() 작성
    // 점수 기준 오름차순 정렬
    @Override
    public int compareTo(ComparableStudent other) {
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
        
        ArrayList<ComparableStudent> students = new ArrayList<>();

        students.add(new ComparableStudent("철수", 80));
        students.add(new ComparableStudent("영희", 95));
        students.add(new ComparableStudent("민수", 70));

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
        for (ComparableStudent student : students) {
            System.out.println(student.getStudentInfo());
        }
    }
}
