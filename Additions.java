/*create a class Addition, which has three constructor to set members first constructor
will set two int values, second constructor will set two first value and third constructor will set three int 
value also, create a function to display the sum */

class Additions {
    int a, b, c;

    // First constructor to set two int values
    Additions(int x, int y) {
        a = x;
        b = y;
        c = 0; // Default value for c
    }

    // Second constructor to set two first values and third value as default
    Additions(int x) {
        a = x;
        b = 0; // Default value for b
        c = 0; // Default value for c
    }

    // Third constructor to set three int values
    Additions (int x, int y, int z) {
        a = x;
        b = y;
        c = z;
    }

    // Function to display the sum
    void displaySum() {
        int sum = a + b + c;
        System.out.println("The sum is: " + sum);
    }
    public static void main(String[] args) {
        Additions add1 = new Additions(5, 10);
        add1.displaySum(); // Output: The sum is: 15

        Additions add2 = new Additions(7);
        add2.displaySum(); // Output: The sum is: 7

        Additions add3 = new Additions(3, 4, 5);
        add3.displaySum(); // Output: The sum is: 12
    }
}