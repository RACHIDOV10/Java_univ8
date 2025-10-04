package Lambda;

import java.util.function.Function;

public class DesignPatternStrategy {
    public static void main(String[] args) {
        Function<Integer,Integer> strategie = x -> x*x;
        System.out.println("Résultat: " + strategie.apply(5));
    }
}