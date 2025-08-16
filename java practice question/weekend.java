import java.util.Scanner;
public class weekend {
   public static void main(str[] args) {
    int n;
    System.out.print("Enter a day Number :");
    Scanner r = new Scanner(System.in);
    n = r.nextInt();

    switch(n){
        case 0 : System.out.println("Sunday");
        break;
        case 1 : System.out.println("Monday");
        break;
        case 2 : System.out.println("TuesDay");
        break;
        case 3 : System.out.println("Wednesday");
        break;
        case 4 : System.out.println("Thursday");
        break;
        case 5 : System.out.println("Friday");
        break;
        case 6 : System.out.println("saturday");
        break;
        default : System.out.println("Please Enter A valid Day");
        break;
    }
   } 
}
