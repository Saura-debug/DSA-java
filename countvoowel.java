import java.util.*;
public class countvoowel {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        int num = 0;
         for(int i = 0; i<a.length(); i++){
            char c = a.charAt(i);

            if(Character.isLowerCase(c))
            if( a.charAt(i) == 'a'|| a.charAt(i) == 'i'|| a.charAt(i) == 'o' || a.charAt(i) == 'u' || a.charAt(i) =='e' ){
                num++;

            }
         }

         System.out.println("your total vowel are "+ num);

    }
}