//program to demonstrate different functions of String buffer class.
public class StringBufferOperations{
    public static void main(String[] args){
        StringBuffer sb= new StringBuffer("Beautiful");
        //1.append()
        System.out.println("Append Nepal: "+sb.append("Nepal"));
        //2.insert()
        System.out.println("Insert Wow: "+sb.insert(0,"wow"));
        //3.replace
        System.out.println("Replace Nepal: "+sb.replace(12,17,"place"));
        //4.delete()
        System.out.println("Delete wow: "+sb.delete(0,3));
        //5.reverse()
        System.out.println("Reverse: "+sb.reverse());
        sb.reverse();
        //6.setcharAt
        sb.setCharAt(12,'t');
        System.out.println("Set at index 12: "+sb);
        //7.Capacity
        System.out.println("Capacity: "+sb.capacity());
        //8.length
        System.out.println("Capacity: "+sb.length());
        //9.charAt()
        System.out.println("char at index s: "+sb.charAt(5));
    } 

    

}