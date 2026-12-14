
package week2;

interface Swimmable {

    void swim();
}

interface Flyable10 {

    void fly();
}

class Duck implements Swimmable, Flyable10 {

    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class Q10 {

    public static void main(String[] args) {

        Duck d = new Duck();

        d.swim();
        d.fly();
    }
}
