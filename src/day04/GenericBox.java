package day04;

class Box<T> {

    // 1. T 타입의 private 필드 선언
    private T value;

    // 2. 생성자 작성
    public Box(T value) {
        this.value = value;
    }

    // 3. 값을 변경하는 메서드 작성
    void setValue(T value) {
        this.value = value;
    }

    // 4. 값을 반환하는 메서드 작성
    public T getValue() {
        return value;
    }
}

public class GenericBox {
    public static void main(String[] args) {

        // 5. 문자열을 저장하는 Box 생성
        Box<String> stringBox = new Box<>("Java");

        // 6. 정수를 저장하는 Box 생성
        Box<Integer> integerBox = new Box<>(100);

        // 7. 저장된 값 출력
        System.out.println(stringBox.getValue());
        System.out.println(integerBox.getValue());

        // 8. 값 변경
        stringBox.setValue("Spring");
        integerBox.setValue(200);

        System.out.println(stringBox.getValue());
        System.out.println(integerBox.getValue());
    }
    
}
