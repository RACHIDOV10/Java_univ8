package Lambda;

import java.util.function.IntUnaryOperator;

public class CaptureLambda {
    public static void main(String[] args) {
        int facteur = 10;
        IntUnaryOperator mult = n -> n * facteur;

        System.out.println("5 * " + facteur + " = " + mult.applyAsInt(5));
    }
}