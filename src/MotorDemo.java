public class MotorDemo {

    public static void main(String[] args) {

        WashingMachine wm = new WashingMachine();

        wm.run();
        wm.consume();

        System.out.println("Capacity of the motor is " + Motor.capacity + " kg");
    }
}