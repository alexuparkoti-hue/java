/*create a class compare,which has a read() function to read three numbers from user and function
check() to return largest number among them*/

import java.util.Scanner;

public class Compare{
    private
    int a,b,c;
    public
    void read(){
    Scanner sc =new Scanner(System.in); //scanner class object to read input from user
    System.out.println("enter three numbers:");
    a= sc.nextInt(); // nextIn function to read integer value from user
    b= sc.nextInt();
    c= sc.nextInt();
    }
    int check(){
        if(a>b && a>c){
            return a;
        }
        else if(b>a && b>c){
            return b;
        }
        else{
            return c;
        }
    }
    public static void main(String[] args){
        Compare c= new Compare();
        c.read(); //function call to read the numbers from user
        System.out.println("largest number is:"+c.check());
    }
}
