import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        int sum = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println("Sum = " + sum);

        int product = numbers.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println("Product = " + product);

        int max = numbers.stream()
                .reduce(Integer.MIN_VALUE, Integer::max);
        System.out.println("Max = " + max);
    }
}
