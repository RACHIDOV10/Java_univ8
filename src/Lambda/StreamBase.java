package Lambda;

import java.util.*;

public class StreamBase {
    public static void main(String[] args) {
        List<String> noms = Arrays.asList("Ali", "Sara", "Omar");
        noms.stream()
            .filter(n -> n.startsWith("A"))
            .forEach(System.out::println);
    }
}