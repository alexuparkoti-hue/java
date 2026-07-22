// program to create constructor ovetloading

class Students{
    String name;
    int rollno;
    String address;

    Students(){
        name=null;
        rollno=0;
        address=null;
    }
    Students (String n, int r){
        name=n;
        rollno=r;
        address=null;
    }
    Students (String n, int r, String a){
        name=n;
        rollno=r;
        address=a;
    }
    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Roll No: "+rollno);
        System.out.println("Address: "+address);
    }
    public static void main(String[] args) {
        Students s1 = new Students("Arjun",22);
        s1.displayDetails();
        Students s2 = new Students("John", 101, "123 Main St");
        s2.displayDetails();
        
}   
}