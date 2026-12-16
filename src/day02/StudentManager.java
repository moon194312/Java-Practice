package src.day02;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class StudentManager {

    public static void main(String[] args) {

        // 1. 학생 목록 생성
        ArrayList<Student> students = new ArrayList<>();

        // 2. 사용자 입력 객체 생성
        Scanner sc = new Scanner(System.in);

        // 3. 메뉴 반복
        while (true) {

            System.out.println("\n===== 학생 관리 프로그램 =====");
            System.out.println("1. 학생 등록");
            System.out.println("2. 학생 목록 조회");
            System.out.println("3. 학생 검색");
            System.out.println("4. 학생 삭제");
            System.out.println("5. 종료");
            System.out.print("메뉴를 선택하세요: ");

            int menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("학생 등록");
                    
                    System.out.println("학생 이름: ");
                    String name = sc.next();
                    System.out.println("학번: ");
                    String studentId = sc.next();
                    System.out.println("점수: ");
                    int score;

                    try {
                        score = sc.nextInt();
                        Student student = new Student(name, studentId, score);
                        students.add(student);
                        System.out.println("학생 등록이 완료되었습니다.");
                    } catch(IllegalArgumentException e) {
                        System.out.println("점수는 0~100 사이의 값만 가능합니다.");
                    } catch (InputMismatchException e) {
                        System.out.println("점수는 정수로 입력해주세요.");
                        sc.nextLine();
                    }                   
                    break;

                case 2:
                    System.out.println("학생 목록 조회");       

                    if (students.isEmpty()) {
                        System.out.println("등록된 학생이 없습니다.");
                    } else {
                        System.out.println("===== 학생 목록 =====");
                        for (Student student : students) {
                            System.out.println("이름: " + student.getName());
                            System.out.println("학번: " + student.getStudentId());
                            System.out.println("점수: " + student.getScore());
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.println("학생 검색");

                    System.out.println("검색할 학번: ");
                    String searchId = sc.next();
                    boolean found = false;

                    for (Student student : students) {
                        if (student.getStudentId().equals(searchId)) {
                            found = true;
                            System.out.println("이름: " + student.getName());
                            System.out.println("학번: " + student.getStudentId());
                            System.out.println("점수: " + student.getScore());
                        }
                    }
                    if (!found) {
                        System.out.println("해당 학생을 찾을 수 없습니다.");
                    }
                    break;

                case 4:
                    System.out.println("학생 삭제");

                    System.out.println("삭제할 학번: ");
                    String deleteId = sc.next();

                    Student deleteStudent = null;
                    for (Student student : students) {
                        if (student.getStudentId().equals(deleteId)) {
                            deleteStudent = student;
                        }
                    }
                    if (deleteStudent != null) {
                        System.out.println("== 삭제할 학생 ==");
                        System.out.println("이름: " + deleteStudent.getName());
                        System.out.println("학번: " + deleteStudent.getStudentId());
                        System.out.println("해당 학생을 삭제하시겠습니까? (Y/N)");
                        String answer = sc.next();
                        if ("Y".equalsIgnoreCase(answer)) {
                            students.remove(deleteStudent);
                            System.out.println("학생이 삭제 되었습니다.");
                        } else {
                            System.out.println("학생 삭제를 취소했습니다.");
                        }
                    } else {
                        System.out.println("해당 학생을 찾지 못했습니다.");
                    }   
                    break;

                case 5:
                    System.out.println("프로그램을 종료합니다.");
                    sc.close();
                    return;

                default:
                    System.out.println("잘못된 메뉴입니다.");
            }
        }
    }
}