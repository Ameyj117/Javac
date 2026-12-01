class LivingThing {
    void breathe() {
        System.out.println("Breathing");
    }
}
class Animal extends LivingThing {
    void eat() {
        System.out.println("Eating");
    }
}
class Dog extends Animal {
    void bark(){
        System.out.println("Barking");
    }
}
 public class MultilvlInheritance {
    public static void main(String[] args){
        Dog obj =new Dog();
        obj.bark();
        obj.eat();
    }
 }

