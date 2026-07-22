import java.util.Scanner;

public class CompareNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter third number: ");
        double num3 = sc.nextDouble();

        double greatest = num1;
        double least = num1;

        if (num2 > greatest) greatest = num2;
        if (num3 > greatest) greatest = num3;

        if (num2 < least) least = num2;
        if (num3 < least) least = num3;

        System.out.println("\nGreatest number: " + greatest);
        System.out.println("Least number: " + least);

        sc.close();
    }
}
