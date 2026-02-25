import java.util.Scanner;

interface Salary {

    double earnings();
    double deductions();
    double bonus();
}

abstract class Manager implements Salary {

    double basic;

    Manager(double basic) {
        this.basic = basic;
    }

    public double earnings() {
        return basic + (0.80 * basic) + (0.15 * basic);
    }

    public double deductions() {
        return 0.12 * basic;
    }

    // bonus() not implemented → class must be abstract
}

class Substaff extends Manager {

    Substaff(double basic) {
        super(basic);
    }

    public double bonus() {
        return 0.50 * basic;
    }
}

