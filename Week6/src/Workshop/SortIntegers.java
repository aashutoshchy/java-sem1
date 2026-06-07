package Workshop;
import java.util.*;

public class SortIntegers {
    public static void main(String[] args) {
        Integer[] arr = {5, 2, 9, 1, 3};

        Arrays.sort(arr);
        System.out.println("Ascending: " + Arrays.toString(arr));

        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println("Descending: " + Arrays.toString(arr));
    }
}