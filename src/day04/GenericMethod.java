package day04;

public class GenericMethod {
    
    // 1. 제네릭 메서드 선언
    // 두 개의 T 타입 데이터를 전달받기
    public static <T> void printTwo(T data1, T data2) {
        System.out.println(data1);
        System.out.println(data2);
    }


    public static void main(String[] args) {
        
        // 2. String 데이터 전달
        printTwo("Java", "Python");

        // 3. Integer 데이터 전달
        printTwo(10, 20);

        // 4. Double 데이터 전달
        printTwo(1.5, 2.5);

    }
}
