package Lambda;

import java.util.*;
import java.util.stream.*;

public class MiniProjet {
    public static void main(String[] args) {
        List<String> etudiants = Arrays.asList("Ali", "Sara", "Omar", "Yassine");
        List<String> resultat = etudiants.stream()
                                         .filter(n -> n.length() > 3)
                                         .sorted()
                                         .collect(Collectors.toList());
        resultat.forEach(System.out::println);
    }
}