import java.util.Scanner;
public class sumdigits {  // 126 - 1+2+6 - 9
   public static void main(str[] args) {
    int n,r,sum=0; 
    System.out.print("Enter Any Number");
    Scanner ref = new Scanner(System.in);
    n=ref.nextInt();

    while(n>0)
    {
        r=n%10;
        sum=sum+r; // 0+6  6+2  8+1 9
        n=n/10;

    }
System.out.println("Sum of digits" + sum);
   } 
}
