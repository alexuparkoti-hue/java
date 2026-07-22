class Student {
    String name;
    int roll;

    void setDetails(String n, int r) {
        name = n;
        roll = r;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
    }
}

class Teacher {
    String name;
    String subject;

    void setDetails(String n, String s) {
        name = n;
        subject = s;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Subject: " + subject);
    }
}

class Main {
    public static void main(String[] args) {

        // Student objects
        Student s1 = new Student();
        s1.setDetails("Alex", 101);
        s1.displayDetails();

        Student s2 = new Student();
        s2.setDetails("John", 102);
        s2.displayDetails();

        // Teacher objects
        Teacher t1 = new Teacher();
        t1.setDetails("Mr. Smith", "Mathematics");
        t1.displayDetails();

        Teacher t2 = new Teacher();
        t2.setDetails("Ms. Johnson", "English");
        t2.displayDetails();
    }
}