package Workshop;
import java.util.*;

public class SetOperations {
    
    public static Set<String> performUnion(Set<String> s1, Set<String> s2) {
        Set<String> result = new HashSet<>(s1);
        result.addAll(s2);
        return result;
    }

    public static Set<String> performIntersection(Set<String> s1, Set<String> s2) {
        Set<String> result = new HashSet<>(s1);
        result.retainAll(s2);
        return result;
    }

    public static Set<String> performDifference(Set<String> s1, Set<String> s2) {
        Set<String> result = new HashSet<>(s1);
        result.removeAll(s2);
        return result;
    }

    public static void main(String[] args) {
        Set<String> set1 = new HashSet<>(Arrays.asList("Dog", "Cat", "Elephant", "Lion"));
        Set<String> set2 = new HashSet<>(Arrays.asList("Cat", "Giraffe", "Dog", "Monkey"));

        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);

        System.out.println("Union: " + performUnion(set1, set2));
        System.out.println("Intersection: " + performIntersection(set1, set2));
        System.out.println("Difference (Set1 - Set2): " + performDifference(set1, set2));
    }
}