// lets a[5] = 34 56 78 32 12 --> 78 56 34 32 12
import java.util.Scanner;
public class decendingarr {
    public static void main(str[] args) {
        int a[] = new int[5]; int temp;
        Scanner r = new Scanner(System.in);
        System.out.println(" enter the value in arrays");

        for(int i=0;i<5;i++)
        {
            a[i] = r.nextInt();
        }
        for(int i=0;i<a.length;i++){

            for(int j=i+1;i<a.length;j++)
            {
                if(a[i]<a[j]){
                    temp=a[i];
                    a[i] =a[j];
                    a[j]=a[i];
                }
            }
        }
        for(int i=0;i<5;i++)
        {
            System.out.println(a[i]+" ");
        }
}
}
