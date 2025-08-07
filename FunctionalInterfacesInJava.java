import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FunctionalInterfacesInJava {

    // Declare a functional interface with a single abstract method
    @FunctionalInterface
    interface Action {
        void perform();
    }

    public static void main(String[] args) {
        // Implement the Action interface using a lambda expression
        Action greet = () -> System.out.println("Hello from Action!");

        // Invoke the method
        greet.perform(); // Output: Hello from Action!

        Function<String, Integer> lengthFunction = str -> str.length();
        System.out.println(lengthFunction.apply("Hello")); // Output: 5

        BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
        System.out.println(sum.apply(10, 5)); // Output: 15

        Consumer<String> printer = msg -> System.out.println("Message: " + msg);
        printer.accept("Hello World!");

        BiConsumer<String, Integer> logEntry = (key, value) -> System.out.println("Key: " + key + ", Value: " + value);
        logEntry.accept("Speed", 80);

        Supplier<Double> randomSupplier = () -> Math.random();
        System.out.println(randomSupplier.get());

        Predicate<String> isEmpty = str -> str.isEmpty();
        System.out.println(isEmpty.test("")); // true

        BiPredicate<String, String> areEqual = (s1, s2) -> s1.equalsIgnoreCase(s2);
        System.out.println(areEqual.test("hello", "HELLO")); // true

        UnaryOperator<String> upperCase = str -> str.toUpperCase();
        System.out.println(upperCase.apply("java")); // JAVA

        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println(multiply.apply(4, 5)); // 20

    }
}
