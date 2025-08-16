import java.util.Scanner;
public class factor { // input 10 ----> 1 2 5 10 -- 10 can be divide by this number
    public static void main(str[] args) {
        int n;
        System.out.println("enter any number :");
        Scanner r = new Scanner(System.in);
        n = r.nextInt(); // n-4

        for(int i=1; i<=n; i++){ // i=1 i=2 i=3 i=4
            if(n%i==0){ // 4%1==0 - 1  4%2==0 4%4==0
                System.out.println(i+ " ");
            }
        }

    }
}
