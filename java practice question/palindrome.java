import java.util.Scanner;
public class palindrome { // 121 121 131 131 333 333
    public static void main(str[] args) {
        int n,s=0,c,r;
        System.out.println("Enter any number :");
        Scanner ref = new Scanner(System.in);
        n=ref.nextInt(); // 121
        c=n; // 121

        while(n>0){ // 121>0
            r=n%10; // 121%10 - 1 -2
            s=(s*10)+r; // 0+1 1*10+2 12 12*10+1 - 121
            n=n/10; // n = 12 - 1
        }
        if(c==s)
        System.out.println("palindrome number");
        else
        System.out.println("not palindrome number ");


    }
}
