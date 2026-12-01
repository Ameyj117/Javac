class Shape {
    void describe(){
        System.out.println("I am a shape");
    }
}
class Circle extends Shape {
    void draCircle(){
        System.out.println("Drawing circle");
    }
}
class Rectangle extends Shape {
    void drawRectangle(){
        System.out.println("Drawing Rectangle");
    }
}
public class HierarchicalInheritance {
    public static void main(String[] args){
        Circle obj = new Circle();
        obj.describe();
        obj.draCircle();
        Rectangle r = new Rectangle();
        r.describe();
        r.drawRectangle();
    }
}