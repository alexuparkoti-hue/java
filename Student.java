// create a class student to set details(name, rollno) and display the details of student using constructor and method

class Student{
    String name;
    int roll;
     void setDetails(String n, int r){
        name=n;
        roll=r;
     }
     void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Roll No: "+roll);
     }
     public void main(String[] args){
        Student s1= new Student();
        s1.setDetails("Alex", 101);
        s1.displayDetails();
        Student s2= new Student();
        s2.setDetails("John", 102);
        s2.displayDetails();
     }
}