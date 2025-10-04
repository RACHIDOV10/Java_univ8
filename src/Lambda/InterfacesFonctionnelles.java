package Lambda;

import java.util.function.*;

public class InterfacesFonctionnelles {
    public static void main(String[] args) {
        Predicate<String> estVide = s -> s.isEmpty();
        Consumer<String> afficheur = s -> System.out.println("Texte: " + s);
        Function<String, Integer> longueur = s -> s.length();
        Supplier<Double> aleatoire = () -> Math.random();

        System.out.println(estVide.test(""));
        afficheur.accept("Bonjour");
        System.out.println(longueur.apply("Lambda"));
        System.out.println("Nombre aléatoire: " + aleatoire.get());
    }
}