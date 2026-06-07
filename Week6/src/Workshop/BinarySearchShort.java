package Workshop;
import java.util.*;

public class BinarySearchShort {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9, 11));

        int index = Collections.binarySearch(list, 7);

        if (index >= 0)
            System.out.println("Element found at index: " + index);
        else
            System.out.println("Element not found");
    }
}