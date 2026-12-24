package dev.leo.sandbox.shelf;

// 1. the contract: "has a run() method"
interface Action {
    void run();
}

// 2. the long way: a class that keeps the contract
class SayHi implements Action {
    @Override
    public void run() {
        System.out.println("hi");
    }
}

public class ActionDemo {
    // 3. accepts ANY object whose class implements Action
    static void runTwice(Action action) {
        action.run();
        action.run();
    }

    public static void main(String[] args) {
        runTwice(new SayHi());                      // long way
        runTwice(() -> System.out.println("hi"));   // short way: Java writes the class for you
    }
}