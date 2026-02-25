interface Motor {

    int capacity = 5;   // in kg (by default public static final)

    void run();
    void consume();
}

class WashingMachine implements Motor {

    public void run() {
        System.out.println("Washing Machine is running");
    }

    public void consume() {
        System.out.println("Washing Machine is consuming electricity");
    }
}

