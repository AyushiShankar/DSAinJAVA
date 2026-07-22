package AdvanceJavaConcepts;

class Outer {

    int age;

    public void display() {
        System.out.println("Outer class method");
    }

    class B {
        public void display() {
            System.out.println("Inner class method");
        }
    }
}

abstract class C {
    public void display() {
        System.out.println("Another class method");
    }

    abstract void sum();

    class D {
        public void display() {
            System.out.println("Inner class D method");
        }
    }
}

public class InnerClass {

    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.display();
        Outer.B inner = outer.new B();
        inner.display();

        Outer out = new Outer() {

            public void display() {
                System.out.println("Anonymous inner class method");
            }
        };
        out.display();

       

    }

}
