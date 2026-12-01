public class MethodOverriding {
    public static void main(String[] args) {
        Derived obj = new Derived();
        obj.display();
    }
}
class Base {
    void display() {
        System.out.println("Display method in Base class");
    }
}
class Derived extends Base {
    @Override
    void display() {
        System.out.println("Display method in Derived class");
    }
}
