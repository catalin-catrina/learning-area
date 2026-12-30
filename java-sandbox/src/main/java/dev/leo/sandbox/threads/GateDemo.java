package dev.leo.sandbox.threads;

public class GateDemo {
    private static int visitors = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread north = new Thread(() -> countPeople());
        Thread south = new Thread(() -> countPeople());

        north.start();   // north begins counting, main does NOT wait here
        south.start();   // south counts at the same time as north

        north.join();    // main waits here until north is finished
        south.join();    // same for south

        System.out.println("Visitors: " + visitors);
    }

    private static void countPeople() {              // no synchronized here anymore
        for (int i = 0; i < 1_000_000; i++) {
            countOne();                              // was: visitors = visitors + 1;
        }
    }

    private static synchronized void countOne() {    // new method
        visitors = visitors + 1;
    }
}