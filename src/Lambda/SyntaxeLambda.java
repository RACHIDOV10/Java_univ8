package Lambda;

import java.util.function.*;

public class SyntaxeLambda {
    public static void main(String[] args) {
        Runnable r1 = () -> System.out.println("Hello");
        Consumer<String> c1 = s -> System.out.println(s);
        BiFunction<Integer, Integer, Integer> max = (a, b) -> a > b ? a : b;

        r1.run();
        c1.accept("Exemple lambda");
        System.out.println("Max: " + max.apply(10, 20));
    }
}