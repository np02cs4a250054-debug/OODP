
package week2;

interface Runnable {

    void run();
}

class Car9 implements Runnable {

    public void run() {
        System.out.println("Car is running.");
    }
}

public class Q9 {

    public static void main(String[] args) {

        Car9 c = new Car9();

        c.run();
    }
}
