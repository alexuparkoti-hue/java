// program to demnonstrate string function

public class StringOperation{
    public static void main(String[] args){
        String s= "beautiful Nepal";
        //charAt
        System.out.println("Character at index 5: "+s.charAt(5));
        //lenght
        System.out.println("lenght: "+s.length());
        //substring 
        System.out.println("lenght"+s.substring(10));
        //contains
        System.out.println("Constains 'chaina': "+s.contains("Chaina"));
        //indexof
        System.out.println("Index of 'N': "+s.indexOf('N'));
        //equals
        System.out.println("Equals 'beautiful Nepal': "+s.equals("beautiful Nepal"));
        //equalsignorance
        System.out.println("Is it 'beautiful Nepal': "+s.equalsIgnoreCase("beautiful NEPAL"));
        //compare
        System.out.println("Compare with 'Better Nepal':"+s.compareTo("Better Nepal"));
        
    }


}