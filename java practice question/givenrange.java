import java.util.*;
public class givenrange {
    // EVEN 10 - 0+2+4+6+8+10
    // ODD 11 - 1+3+5+7+9+11
    public static void main(str[] args) {
        int n, i, sum=0;
        System.err.println("Enter Range :");
        Scanner r = new Scanner(System.in);
        n = r.nextInt();

        if(n%2==0){         // if 10 divide by 2 then if block code execute
            for(i=0;i<=n;i=i+2){    //0<=10 ,2<=10, 4<=10, 6<=10,....
         sum=sum+i;              // 0+2+,4+,6+8+10 -20
            }
            System.out.println("Sum of Even number :"+ sum);
        }
        else{
            for(i=1; i<=n;i=i+2){
                sum = sum+i;
            }
            System.out.println("Sum of Odd number :"+ sum);
        }
    }
}
