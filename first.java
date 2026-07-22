public class first{
    public static void main(String[] args) {
        System.out.println("hello java programming ");
        
        // variables
        String name ="alex";
        int age=20;
        String neighbour ="bob";
        String friend ="neigbhour";    
        System.out.println("my name is " + name);
        System.out.println("my age is " + age);
        System.out.println("my neighbour is " + neighbour);
        System.out.println("my friend is " + friend);
// java types primitive //
          Byte Age=20;
          int Number=1234567890;
          long Number2=1233445566778899L;
          float Pi= 3.14F;
          char Letter='A';
          boolean isjavafun=true;

      

// java types non primitive //
            String Name="alexuparkoti";
            System.out.println(Name.length());

//string concatenation
            String firstName="alex";
            String lastName="uparkoti";
            String fullName=firstName +" " + lastName; //" " gives the space between the forst line and seconf line.
            System.out.println(fullName);

// string charAt
            String name3="John";
            System.out.println(name3.charAt(0));


// string replace 
String name4="Alex";
String name5=name4.replace("A","E");
System.out.println(name5);
System.out.println(name4);




// string substring
String name6="Alex and bob";
System.out.println(name6.substring(5,9)); // it will print alex because it starts from 0 and ends at 4 but it will not include 4
        }

}