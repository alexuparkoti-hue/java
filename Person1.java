//create a class person, which will read name and age from user and display them using appropriate functions.//

import java.util.Scanner;

public class Person1{
    private
    String name;
    int age;
    public
    void read(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name:");
        name =sc.nextLine();
        System.out.println("Enter age:");
        age = sc.nextInt();

    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("age:"+age);
    }
    public static void main(String[] args){
        Person1 p= new Person1();
        p.read();
        p.display();
    }
}
