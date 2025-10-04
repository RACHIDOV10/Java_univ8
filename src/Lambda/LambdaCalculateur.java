package Lambda;

@FunctionalInterface
interface Calculateur {
    int calculer(int a, int b);
}

public class LambdaCalculateur {
    public static void main(String[] args) {
        Calculateur addition = (a, b) -> a + b;
        System.out.println("5 + 3 = " + addition.calculer(5, 3));
    }
}