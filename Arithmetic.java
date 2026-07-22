import java.util.Scanner;

public class Arithmetic {
    private
    int a,b;
    public
    void read(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        a= sc.nextInt();
        b= sc.nextInt();
    }
    void add(){
        System.out.println("Sum is:"+(a+b));
    }
    void sub(){
        System.out.println("Difference is:"+(a-b));
    }
    void mul(){
        System.out.println("Product is:"+(a*b));
    }
    void div(){
       System.out.println("division is:"+(a/b));
    }                   
    public static void main(String[] args){
        Arithmetic ar= new Arithmetic();
        ar.read();
        ar.add();
        ar.sub();
        ar.mul();
        ar.div();
    }
}
