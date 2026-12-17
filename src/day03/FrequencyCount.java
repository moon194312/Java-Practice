package src.day03;
import java.util.HashMap;

public class FrequencyCount {
    public static void main (String[] args) {
        int[] numbers = {1, 2, 2, 3, 1, 4, 2, 3};
        HashMap<Integer, Integer> countMap = new HashMap<>();

        for (Integer number : numbers) {
            countMap.put(
                number,
                countMap.getOrDefault(number, 0) + 1
            );
        }

        for (Integer key : countMap.keySet()) {
            System.out.println(key + ": " + countMap.get(key) + "번");
        }
    }
}
