package dev.leo.sandbox.memory;

public class WarmUpDemo {
    public static void main(String[] args) {
        for (int round = 1; round <= 10; round++) {
            long start = System.nanoTime();
            long total = addUp();
            long micros = (System.nanoTime() - start) / 1_000;
            System.out.println("round " + round + ": " + micros + " microseconds (total " + total + ")");
        }
    }

    private static long addUp() {
        long total = 0;
        for (int i = 0; i < 100_000; i++) {
            total = total + i % 7;
        }
        return total;
    }
}