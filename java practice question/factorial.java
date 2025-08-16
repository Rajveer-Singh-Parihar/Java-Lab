import java.util.Scanner;
public class factorial { //5 - 5*4*3*2*1 = 125
    public static void main(str[] args) {
        int n ,fact=1;  // n=5
        System.out.println("Enter any number");
        Scanner r = new Scanner(System.in);
        n=r.nextInt();

        for(int i=1; i<=n; i++){ // i=1 i<=5 - 12345
            fact=fact*i; // 1*1 =1 2*1 =2  2*3 =6 6*4=24 24*5=120
        }
        System.out.println("Factorial of Number = " + fact);
    }
}
