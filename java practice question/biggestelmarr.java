import java.util.Scanner;
public class biggestelmarr {
    public static void main(str[] args) {
        int a[] = new int[5]; int max;
        Scanner r = new Scanner(System.in);
        System.out.println(" Enter Array elements");
        for(int i=0;i<5;i++)
        {
            a[i] = r.nextInt();
        }
         max = a[0];
         for( int i=1;i<4;i++)
         {
            if(a[i]>max) // 20>30
            {
                max=a[i];
            }
         }
         System.out.println("Maximum Elements " + max);
    }
}
