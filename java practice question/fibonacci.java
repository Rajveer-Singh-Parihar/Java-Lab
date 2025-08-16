import java.util.*;
public class fibonacci {
    /*
     0+1+1+2+3+5+8+13
     0,1,1,2,3,5,8,13,....
     */
    public static void main(str[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int a = 0;
        int b = 1;
        int count = 2;

        while(count<=n){
            int temp = b;
            b = b+a;
            a = temp;
            count++;
        }
        System.out.println(b);
    }
}
