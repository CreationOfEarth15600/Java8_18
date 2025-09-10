import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(
                1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 5, 8, 54, 11, 13
        ));

        Optional<Integer> sum = numbers.stream()
                .distinct()
                .filter(num -> num % 2 == 0)
                .peek(n -> System.out.print(n + " "))
                .reduce(Integer::sum);

        System.out.println("\n" + sum);
    }
}