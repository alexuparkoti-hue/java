// program to demonstrate uses of setter and getter function using object.

class Person {
    private int a,b;

    public void seta(int a){
        this.a = a;
    }

    public void setb(int b){
        this.b = b;
    }

    int geta(){
        return a;
    }

    int getb(){
        return b;
    }
    int sum(){
        return(a+b);
    }
    int sub(){
        return(a-b);
    }
}

public class main {
    public static void main(String[] args) {
        Person p = new Person();
        p.seta(10);
        p.setb(20);
        System.out.println("Sum is :"+p.sum());
        System.out.println("subtract is:"+p.sub());
        System.out.println("value of a is :"+p.geta());
        System.out.println("value of b is :"+p.getb());
    }
}