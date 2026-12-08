package src.day01;

import java.util.ArrayList;

public class ArrayListPractice {
    public static void main(String[] args) {

        // 1. ArrayList 생성
        ArrayList<Student> students = new ArrayList<>();

        // 2. Student 객체 5개 추가
        students.add(new Student("2026002", "이가경", 90));
        students.add(new Student("2026003", "김태웅", 87));
        students.add(new Student("2026004", "홍석원", 79));
        students.add(new Student("2026005", "하나코", 65));
        students.add(new Student("2026001", "이애영", 80));
        
        // 3. 학생 수 출력
        System.out.println(students.size());

        // 4. 반복문으로 전체 학생 출력
        /*
        for(int i=0; i<students.size(); i++) {
            System.out.println(students.get(i).getStudentInfo());
        }
        */
        for(Student student : students) {
            System.out.println(student.getName());
        }
    }
}
