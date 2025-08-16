import java.util.Scanner;
public class averagearr { // a[5] = 10,20,30,40,50 -->150 = avg 150/5 - 30
    public static void main(str[] args) {
        int a[] = new int[5]; int sum=0; double avg;
        Scanner r = new Scanner(System.in);
        System.out.println("enter Arrray elements");

        for( int i=0;i<=5;i++){
            a[i] = r.nextInt();
        }

        System.out.println(" array elements are:");
        for( int i=0;i<=5;i++){
            System.out.println(a[i]+" ");
        }

        for( int i=0;i<=5;i++){
            sum=a[i]+sum;
        }
        avg=sum/5.0;
        System.out.println(sum + " "+avg);

    }
}
