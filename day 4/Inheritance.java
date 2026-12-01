public class Inheritance {
    public static void main(String[] args){
        Derived obj= new Derived();
        obj.fun2();
        int res =obj.num2;
    }
}
class Base{
    int num1=10;
    int num2=20;
    void diplay(){
        System.out.println("inside display");
    }
    void fun(){
        System.out.println("insifde fun");
    }
}
class Derived extends Base{
    int num3=30;
    int num4=40;
    void diplay2(){
        System.out.println("inside display 2" +num2);
    }
    void fun2(){
        System.out.println("insifde fun 2");
    }
}