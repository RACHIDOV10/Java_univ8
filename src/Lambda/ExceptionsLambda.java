package Lambda;

import java.util.function.Function;

public class ExceptionsLambda {
    public static void main(String[] args) {
        Function<String, Integer> safeParse = s -> {
            try { return Integer.parseInt(s); }
            catch (Exception e) { return -1; }
        };

        System.out.println(safeParse.apply("123"));
        System.out.println(safeParse.apply("abc"));
    }
}