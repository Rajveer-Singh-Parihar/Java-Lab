import java.util.*;
public class vorc { // vowel or consonent
    public static void main(str[] args) { // vowel or consonent
        char ch;
        System.out.println("Enter any character :");
        Scanner r = new Scanner (System.in);
         ch = r.next().charAt(0);

        if(ch =='a' || ch =='e' || ch =='i' || ch == 'o' || ch == 'u'){ //JAB BHI CONDITION BT HO JAYE TO AANKH BANDH KARKE IF ELSE USE KAR LE JEYE.
           System.out.println("Vowel");
         }
         else{
            System.out.println("Consonant");
         }
    }
}
