// 0  1 2 3 6 11 20
import java.util.Scanner;
public class tribonnacci {
    public static void main(str[] args) {

        int a=0,b=1,c=2,d,term;

        System.out.print("Enter Term");
        Scanner r = new Scanner(System.in);
        term = r.nextInt();  // 7
        
        for(int i=1;i<=term;i++)
        {
        System.out.print(a + " ");
        d=a+b+c;
        a=b;
        b=c;
        c=d;
        }
    }
}
