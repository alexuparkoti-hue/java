/* create a class bike which has following details brand, version, speed and price.
   create a parameterized constructor to set these details and display them using function*/

class Bike {
    String brand;
    String version;
    int speed;
    float price;

    Bike(String b, String v, int s, float p) {
        brand = b;
        version = v;
        speed = s;
        price = p;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Version: " + version);
        System.out.println("Speed: " + speed + "km/h");
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Bike b1 = new Bike("Bajaj", "Dominar 400", 180, 657000);
        b1.displayDetails();
        Bike b2 = new Bike("Honda", "CBR", 140, 120000);
        b2.displayDetails();
    }
}