package org.example.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class RecapLambda {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(5, 2, 8, 1));

//        nums.forEach(n -> System.out.print(n * 2 + " "));
        nums.removeIf(n -> n % 2 == 0);
        System.out.println(nums);
        System.out.println();

        nums.stream().map(n -> n * 2).forEach(System.out::println);
        System.out.println();

        Function<Integer, Integer> f = n -> n + 1;
        System.out.println(f.apply(4));
    }
}
