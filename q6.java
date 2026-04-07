package workshop5;

public class q6{
    static void test() throws ArrayIndexOutOfBoundsException{
        int[] age={10,20,25,24,28,27,30,31,32};
        System.out.println(age[9]);
    }

    public static void main(String[] args){
        try{
            test();
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Index out of range");
        }
    }
}