package workshop5;

abstract class Shape{
    abstract void calculateArea();
    abstract void calculatePerimeter();
}

class Quadrilateral extends Shape{
    void calculateArea(){
        System.out.println("Area of Quadrilateral");
    }
    void calculatePerimeter(){
        System.out.println("Perimeter of Quadrilateral");
    }
}

public class q1{
    public static void main(String[] args){
        Quadrilateral q=new Quadrilateral();
        q.calculateArea();
        q.calculatePerimeter();
    }
}