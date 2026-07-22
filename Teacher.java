// create a class teacher to set details(name, subject) and display the details of teacher using constructor and method

class Teacher{
    String name;
    String subject;
     void setDetails(String n, String s){
        name=n;
        subject=s;
     }
     void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Subject: "+subject);
     }
     public void main(String[] args){
        Teacher t1= new Teacher();
        t1.setDetails("Mr. Smith", "Mathematics");
        t1.displayDetails();
        Teacher t2= new Teacher();
        t2.setDetails("Ms. Johnson", "English");
        t2.displayDetails();
     }
}