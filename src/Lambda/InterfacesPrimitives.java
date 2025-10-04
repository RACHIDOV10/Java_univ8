package Lambda;

import java.util.function.*;

public class InterfacesPrimitives {
    public static void main(String[] args) {
        IntPredicate estPair = n -> n % 2 == 0;
        IntConsumer affiche = n -> System.out.println("Nombre: " + n);
        IntFunction<String> convert = n -> "Valeur: " + n;
        IntSupplier de = () -> (int)(Math.random() * 6) + 1;

        System.out.println(estPair.test(4));
        affiche.accept(42);
        System.out.println(convert.apply(100));
        System.out.println("Dé: " + de.getAsInt());
    }
}