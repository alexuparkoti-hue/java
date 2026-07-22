/*create a class circle , which has a constructor to set radius and a function to return area of cricle
, use this class to display area of circle of 10 circles*/
import java.util.Scanner;
class Circle {
    float radius;
    Circle (float radius){
        this.radius = radius;
    }
    float area(){
        return (float) (3.14 * radius * radius);
    }
public static void main(String[] args) {
    int i;
    float r;
    Scanner sc = new Scanner(System.in);        
    Circle[] c = new Circle[10];    
    for(i = 0; i < 10; i++){
        r = sc.nextFloat();
        c[i] = new Circle(r);
    }
    for(i = 0; i < 10; i++){
        System.out.println("Area of circle " + (i + 1) + " is: " + c[i].area());
    }
}
}
    