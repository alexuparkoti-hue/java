/*create a class Animal which has name and weight , also create a default constructor to intilize 
these two fields and a function to display them */


public class Animal{
    private
    String name;
    int Weight ;
    public 
    Animal(){
     name="Elephent";
     Weight=100000;
    }
    void display(){
        System.out.println("Animal Name:" +name);
        System.out.println("animal weight:" +Weight);
    }
    public static void main(String[] args){
        Animal a1=new Animal();
        a1.display();
    }
}