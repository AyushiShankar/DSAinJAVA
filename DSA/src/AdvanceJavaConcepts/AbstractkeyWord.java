package AdvanceJavaConcepts;

abstract class NameA {
    public void display() {
        System.out.println("This is a display method");
    }

    abstract public void show();
}

abstract class NameB extends NameA {
    public void show() {
        System.out.println("This is a show method");
    }
abstract public void magic();

}

class NameC extends NameB {
    public void magic() {
        System.out.println("This is a magic method");
    }
}

public class AbstractkeyWord {

    public static void main(String[] args) {

        NameC obj = new NameC();
        obj.display();
        obj.show();
        obj.magic();

    }

}
