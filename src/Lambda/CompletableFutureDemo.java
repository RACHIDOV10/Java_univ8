package Lambda;

import java.util.concurrent.*;

public class CompletableFutureDemo {
    public static void main(String[] args) {
        CompletableFuture.supplyAsync(() -> "Résultat async")
                         .thenAccept(System.out::println);
    }
}