import java.util.Scanner;
public class primebwtwo { // khud se divisible hone wale number -start - 2
    public static void main(str[] args) { // input - 10,20 = 11 13 17 19
        
        int n1,n2,i,j;

        System.out.println("Enter Two Number");
        Scanner r = new Scanner(System.in);
        n1=r.nextInt();
        n2=r.nextInt();

        for( i=n1; i<=n2; i++){
            for( j=2;j<=i;j++)
            {
               if(i%j==0)
               break;
            }
            if(i==j)
            System.out.println(j + " ");
        }
    }
}
