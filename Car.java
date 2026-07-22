//  program to demonstrate the concept of encapaulation using class and its member.

public class Car{
    private 
    String brand;
    int speed;
    public
    
    void setBrand(String brand){
      this.brand =brand;
    }
    String getBrand(){
        return brand;
    }
    void setSpeed(int speed){
    this.speed = speed;
    }
    int getSpeed(){
        return speed;
    }
    public static void main(String[] args){
        Car c1 = new Car();
        c1.setBrand("Ferrari");
        c1.setSpeed(300);
        System.out.println("Brand of the car is :" + c1. getBrand());
        System.out.println("The speed of car is :" + c1. getSpeed());
    }
}
