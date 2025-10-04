package Lambda;

@FunctionalInterface
interface TriFunction<A,B,C,R> {
    R apply(A a, B b, C c);
}

public class TriFunctionTest {
    public static void main(String[] args) {
        TriFunction<Integer,Integer,Integer,Integer> somme = (a,b,c) -> a+b+c;
        System.out.println("Somme: " + somme.apply(1,2,3));
    }
}