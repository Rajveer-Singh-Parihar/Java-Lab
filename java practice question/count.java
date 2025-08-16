import java.util.Scanner;
public class count {
    public static void main(str[] args) {
        int n,count=0;
        System.out.println("Enter a Number"); //n=123 (3digits)
        Scanner r = new Scanner(System.in);
        n=r.nextInt();
         
        while(n>0){ //123>0
            n=n/10;   // 123/10 =12  12/10=1  1/10=0
            count++;  // 1/2/3 -- 123
        }
        System.out.println("number of digits : "+count);
    }
}
