/*create a class computer which has some details( brand, RAM, storage, price ). create parameterized 
constructor to set these details and a function to display them*/

class Computer{
    String brand;
    int RAM;
    int storage;
    float price;

    Computer(String b, int r, int s, float p){
        brand=b;
        RAM=r;
        storage=s;
        price=p;
    }
    void displayDetails(){
        System.out.println("Brand:" +brand);
        System.out.println("RAM:" +RAM+"GB");
        System.out.println("Storage:" +storage+"GB");
        System.out.println("price:" +price+);
    }
    public static void main(String[] args){
        Computer c1= new Computer("Dell", 16, 512, 75000);
        c1.displayDetails();
        Computer c2= new Computer("HP", 8, 256, 50000);
        c2.displayDetails();
    }



}
