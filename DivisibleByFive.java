
    import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DivisibleByFive {
    public static void main(String[] args) {
        // Create ArrayList with given numbers
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 4, 5, 20, 30, 6));

        // Use Stream to filter numbers divisible by 5 and print them
        numbers.stream()
               .filter(n -> n % 5 == 0)   // condition for divisibility by 5
               .forEach(System.out::println); // print each number
    }
}

