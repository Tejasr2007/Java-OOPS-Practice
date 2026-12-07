
abstract class Insurance {
    private int policyId;
    private String customerName;

    Insurance(int policyId, String customerName) {
        this.policyId = policyId;
        this.customerName = customerName;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("Policy ID: " + policyId);
        System.out.println("Customer: " + customerName);
        System.out.println("Premium: " + calculatePremium());
    }
}

class CarInsurance extends Insurance {
    double carValue;

    CarInsurance(int id, String name, double value) {
        super(id, name);
        carValue = value;
    }

    double calculatePremium() {
        return carValue * 0.05;
    }
}

class BikeInsurance extends Insurance {
    double bikeValue;

    BikeInsurance(int id, String name, double value) {
        super(id, name);
        bikeValue = value;
    }

    double calculatePremium() {
        return bikeValue * 0.03;
    }
}

class HealthInsurance extends Insurance {
    int age;

    HealthInsurance(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }

    double calculatePremium() {
        return age * 100;
    }
}

public class Main5 {
    public static void main(String[] args) {
        Insurance i;

        i = new CarInsurance(101, "Teju", 500000);
        System.out.println("Car Insurance");
        i.displayReport();

        System.out.println();

        i = new BikeInsurance(102, "Chandu", 100000);
        System.out.println("Bike Insurance");
        i.displayReport();

        System.out.println();

        i = new HealthInsurance(103, "Ravi", 30);
        System.out.println("Health Insurance");
        i.displayReport();
    }
}
