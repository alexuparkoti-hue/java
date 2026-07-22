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
        Bike b1 = new Bike("Yamaha", "R15", 150, 150000);
        b1.displayDetails();
        Bike b2 = new Bike("Honda", "CBR", 140, 120000);
        b2.displayDetails();
    }
}