//program to throw exception explicity
public class exception {
    public static void main(String args[]) {
        try {
            int age;
            Scanner sc = new Scanner(System.in);
            age = sc.nextInt();
            if (age < 18) {
                throw new IllegalArgumentException("Age must be 18 or older");

            }
            System.out.println("Age is valid: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}