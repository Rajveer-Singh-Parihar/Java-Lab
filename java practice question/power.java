import java.util.Scanner;
public class power {
    public static void main(str[] args) {
        int n,p,result =1;
        System.out.println("Enter Number :"); //5
        Scanner r = new Scanner(System.in);
        n = r.nextInt();
        System.out.println("Enter Power"); // 2
        p = r.nextInt();

        for(int i=1 ; i<=p;i++){ // i=1  - 2
            result= n*result;   // 1*5 =5  5*5 =25
        }
        System.out.println("Power = " + result);
    }
}
