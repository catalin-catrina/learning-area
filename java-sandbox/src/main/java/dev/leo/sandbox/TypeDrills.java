package dev.leo.sandbox;

public class TypeDrills {
    public static double average(int sum, int count) {
        return (double) sum / count;
    }

    public static long toMillis(int days) {
        return (long) days * 24 * 60 * 60 * 1000;
    }

    public static boolean isPremium(String tier) {
        return "premium".equalsIgnoreCase(tier);
    }

    public static int remaining(int capacity, Integer booked) {
        if (booked == null) {
            return capacity;
        }
        if (booked > capacity) {
            return 0;
        }
        return capacity - booked;
    }

    public static boolean sameRow(Integer a, Integer b) {
        if (a == null) {
            return false;
        }
        return a.equals(b);
    }
}
