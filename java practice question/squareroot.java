import java.util.Scanner;
public class squareroot { // square 25 - 5
    public static void main(str[] args) {
        int n;
        System.out.println("Enter Any Number");
        Scanner r = new Scanner(System.in);
        n=r.nextInt();

        double m = Math.sqrt(n);
        System.out.println("Square root of"+n+" is "+m);
    }
}
