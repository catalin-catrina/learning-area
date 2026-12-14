package dev.leo.sandbox.cinema;

import java.util.*;

class Seat {
    private final String row;
    private final int number;

    Seat(String row, int number) {
        this.row = row;
        this.number = number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.row, this.number);
    }

    @Override
    public boolean equals(Object o) {
        System.out.println("equals called");
        if (!(o instanceof Seat other)) return false;
        return Objects.equals(this.row, other.row) && this.number == other.number;
    }
}

public class SeatDemo {
    public static void main(String[] args) {
        Seat a = new Seat("B", 7);
        Seat b = new Seat("B", 7);

        System.out.println(a == b);          // line 1
        System.out.println(a.equals(b));     // line 2

        Set<Seat> booked = new HashSet<>();
        booked.add(a);
        System.out.println(booked.contains(b)); // line 3

        System.out.println(a.hashCode());
        System.out.println(b.hashCode());

        List<Seat> list = new ArrayList<>();
        list.add(a);
        System.out.println(list.contains(b));
    }
}