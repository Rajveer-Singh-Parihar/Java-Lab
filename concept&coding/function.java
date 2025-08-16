import java.util.Scanner;
public class function {
    public static void printFactorial(int n){ // we use camecale - printFactorial
        int factorial = 1;
        for(int i=n; i>=1;i--){
               factorial = factorial *i;
        }
        System.out.println(factorial);
        return;
    }
    public static void main(str[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        printFactorial(n);

    }
}
