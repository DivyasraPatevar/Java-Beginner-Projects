import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {

        // Create a HashSet
        HashSet<Integer> numbers = new HashSet<>();

        // Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);

        // Display the HashSet
        System.out.println("Elements in HashSet: " + numbers);
    }
}