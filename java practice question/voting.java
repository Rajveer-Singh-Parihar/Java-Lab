import java.util.Scanner;
public class voting {
   public static void main(str[] args) {
    int age;
    System.out.println("Enter the age of the person :");
    Scanner r = new Scanner(System.in);
    age=r.nextInt();

   if(age>=18){
    System.out.println("Your eligible for vote");
   }
   else if(age>=50){
    System.out.println("your mature you can also vote");
   }
   else{
    System.out.println("you cant eligible for vote go and study");
   }

   } 
}
