//program to demonstrate different method of character class

public class CharacterDemo{
    public static void main(String[] args){
        char c1= 'a';
        char c2= '7';
        char c3= ' ';

        System.out.println(c1+"Is letter? "+Character.isLetter(c1));
        System.out.println(c2+"Is Digit? " +charcater.isDigit(c2));
        System.out.println(c3+"Is WhiteSpace? "+Character.iswhitespace(c3));
        System.out.println(c1+"to upper "+Character.touppercase(c1));
        System.out.println("Numeric is value of a is: "+character.getNumericvalue(c1));
    }
}