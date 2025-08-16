import java.util.*;

public class condtional {
    public static void main(str[] args) {
        Scanner in = new Scanner(System.in);
        int age = in.nextInt(); // x%2==0 then number is even else the number is odd

        if(age>18){
            System.out.println("ADULT");
        }
        else if(age>50){
          System.out.println("OLD");
        }
        else{
            System.out.println("TEEN AGER");
        }
    }
}

/** 
 SWITCH STATEMENT   age - button in input
 switch(button){
    case 1: System.out.println("hello");
    break;
    case 2: System.out.println("Namste");
    break;
    case 3: System.out.println("bonjour");
    break;
    default: System.out.println("INVALID USER CHOICE");
 }
 */