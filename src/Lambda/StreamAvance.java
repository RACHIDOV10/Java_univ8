package Lambda;

import java.util.*;
import java.util.stream.*;

public class StreamAvance {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6);
        List<Integer> pairs = nums.stream()
                                  .filter(n -> n%2==0)
                                  .map(n -> n*n)
                                  .collect(Collectors.toList());
        System.out.println(pairs);
    }
}