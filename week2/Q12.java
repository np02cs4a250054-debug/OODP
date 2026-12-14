
package week2;

interface A {

    default void show() {
        System.out.println("Interface A show method.");
    }
}

interface B {

    default void show() {
        System.out.println("Interface B show method.");
    }
}

class C implements A, B {

    @Override
    public void show() {

        A.super.show();
        B.super.show();
    }
}

public class Q12 {

    public static void main(String[] args) {

        C obj = new C();

        obj.show();
    }
}
