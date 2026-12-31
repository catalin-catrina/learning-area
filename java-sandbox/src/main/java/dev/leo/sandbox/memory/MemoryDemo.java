package dev.leo.sandbox.memory;

import java.util.ArrayList;
import java.util.List;

public class MemoryDemo {
    public static void main(String[] args) {
        int count = 0;
        List<String> guests = new ArrayList<>();

        addGuest(count, guests);

        System.out.println("count:  " + count);
        System.out.println("guests: " + guests);
    }

    private static void addGuest(int count, List<String> guests) {
        count = count + 1;
        guests.add("Ana");
    }
}