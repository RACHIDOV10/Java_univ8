package Lambda;

import java.util.function.Predicate;

public class ValidationFonctionnelle {
    public static void main(String[] args) {
        Predicate<String> nonVide = s -> !s.isEmpty();
        Predicate<String> min3 = s -> s.length() >= 3;

        System.out.println(nonVide.and(min3).test("Hi"));
        System.out.println(nonVide.and(min3).test("Hello"));
    }
}