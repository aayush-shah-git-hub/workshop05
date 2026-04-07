package workshop5;

interface Animal{
    void eat();
    void walk();
}

interface Printable{
    void display();
}

class Cow implements Animal, Printable{
    public void eat(){
        System.out.println("Cow eats grass");
    }
    public void walk(){
        System.out.println("Cow walks slowly");
    }
    public void display(){
        System.out.println("This is a cow");
    }
}

public class q3{
    public static void main(String[] args){
        Cow c=new Cow();
        c.eat();
        c.walk();
        c.display();
    }
}