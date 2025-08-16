import java.util.Scanner;
public class reverse { // 123 - 321
    public static void main(str[] args) {
        int n,r;
        System.out.print("Enter Any Number : ");
        Scanner ref = new Scanner(System.in);
        n=ref.nextInt(); // 123

        while(n>0){
            r=n%10;  //123%10 - rem 3 12%10 - rem 2 1%10 - rem
            System.out.println(r);// 3 2 1
            n=n/10; // 12 1
        }
    }
}
