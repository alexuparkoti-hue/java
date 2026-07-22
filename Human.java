//program to demonstrate array of objects

public class Human{
    String name;
    int age;

    // Constructor to initialize the members
    Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display the details of the human
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        // Creating an array of Human objects
        Human[] humans = new Human[3];
        
        // Initializing the array with Human objects
        humans[0] = new Human("Alice", 30);
        humans[1] = new Human("Bob", 25);
        humans[2] = new Human("Charlie", 35);

        // Displaying the details of each human in the array
        for (int i = 0; i < humans.length; i++) {
            humans[i].display();
        }
    }
}