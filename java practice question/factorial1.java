import java.util.Scanner;
public class factorial1 {
    public static void main(str[] args) {
        int n;
        System.out.println("Enter Any Number");
        Scanner r = new Scanner(System.in);
        n = r.nextInt();  //5

        factorial1 m = new factorial1();  // non static method ke liye object banana hoga
       int result = m.fact(n);
       System.out.println("Factorial of given Number :"+result);
    }
    int fact(int n)  //5
    {
        if(n==1)
        return 1;
        else
        return  n*fact(n-1);  //5*4*3*2*1 - 20*3 60*2 =120
    }
}
