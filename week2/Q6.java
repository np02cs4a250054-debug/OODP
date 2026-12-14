
package week2;

class Vehicle6 {

    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car6 extends Vehicle6 {

    @Override
    void start() {
        System.out.println("Car started.");
        super.start();
    }
}

public class Q6 {

    public static void main(String[] args) {

        Car6 c = new Car6();

        c.start();
    }
}
