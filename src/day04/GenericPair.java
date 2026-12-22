package day04;

class Pair<T, U> {
    // 1. 필드 선언
    private T first;
    private U second;

    // 2. 생성자 작성
    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    // 3. 첫 번째 값 반환
    public T getFirst() {
        return first;
    }

    // 4. 두 번째 값 반환
    public U getSecond() {
        return second;
    }
}

public class GenericPair {
    public static void main(String[] args) {
        
        // 5. 이름과 점수를 저장하는 Pair 객체 생성
        Pair<String, Integer> student = new Pair<>("Java", 95);

        // 6. 값 출력
        System.out.println(student.getFirst());
        System.out.println(student.getSecond());
    }
    
}
