
package week2;

class Animalee {

    Animalee() {
        System.out.println("Animal created.");
    }
}

class Dogs extends Animalee {

    Dogs() {
        super();
        System.out.println("Dog created.");
    }
}

public class Q5 {

    public static void main(String[] args) {

        Dogs d = new Dogs();
    }
}
