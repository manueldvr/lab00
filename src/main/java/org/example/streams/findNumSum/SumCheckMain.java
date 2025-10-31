package org.example.streams.findNumSum;

public class SumCheckMain {

    public static void main(String[] args) {
        demo(new NaiveTwoSumChecker(), "Naive (O(n²))");
        //demo(new HashTwoSumChecker(), "HashSet (O(n))");
        //demo(new StreamTwoSumChecker(), "Parallel Stream");
    }

    private static void demo(TwoSumChecker checker, String name) {
        System.out.println("=== " + name + " ===");
        checker.add(1);
        checker.add(2);
        checker.add(3);
        checker.add(1);

        System.out.println("check(3): " + checker.check(3)); // true (1+2)
        System.out.println("check(5): " + checker.check(5)); // true (2+3)
        System.out.println("check(10): " + checker.check(10)); // false
        System.out.println();
    }
}
