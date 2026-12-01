class area{
    int squarearea(int l){
        return l*l;
    }
    int rectanglearea(int l,int b){
        return l*b;
    }
    int circlearea(int r){
        return (int)(3.14*r*r);
    }
}
public class areaoverloading {
    public static void main(String[] args){
        area a=new area();
        System.out.println("Area of square: "+a.squarearea(5));
        System.out.println("Area of rectangle: "+a.rectanglearea(5,10));
        System.out.println("Area of circle: "+a.circlearea(7));
    }
}
