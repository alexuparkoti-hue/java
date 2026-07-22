//program to demonstrate StringTokenizer

import java.util.StringTokenizer;

    public class TokenDemo{
        public static void main(String[] args){
            String str= "Raj,AmanSangam";
            StringTokenizer st= new StringTokenizer(str, ",");

            System.out.println("Tokens");
            while(st.hasMoreTokens()){
                System.out.println(st.nextToken());
            }
            System.out.println("Numbers of tokens: "+st.countTokens());
        }
    }
