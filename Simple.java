/*create a program to calculate simple interest of 10 people using the concept of class and object,
use concept of Array of bojects.*/

import java.util.Scanner;
class Simple{
    double principal;
    double rate;
    double time;

    void getData(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        principal = sc.nextDouble();
        System.out.print("Enter rate of interest: ");
        rate = sc.nextDouble();
        System.out.print("Enter time in years: ");
        time = sc.nextDouble();
    }

    void calculateSimpleInterest(){
        double simpleInterest = (principal * rate * time) / 100;
        System.out.println("Simple Interest: " + simpleInterest);
    }

    public static void main(String[] args) {
        Simple[] people = new Simple[10];

        for(int i = 0; i < people.length; i++){
            people[i] = new Simple();
            System.out.println("Person " + (i + 1) + ":");
            people[i].getData();
            people[i].calculateSimpleInterest();
            System.out.println();
        }
    }
    
}

