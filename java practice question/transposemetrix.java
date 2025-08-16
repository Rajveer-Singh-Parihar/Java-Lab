import java.util.Scanner;
public class transposemetrix {
    public static void main(str[] args) {
        int a[][] = new int [2][2];
        Scanner r = new Scanner(System.in);
        System.out.println("Enter the data in the metrix");
        for(int i=0;i<1;i++)  // rows
        {
            for(int j=0;j<1;j++) // column
            {
            a[i][j]=r.nextInt();
            }
        }

        for(int i=0;i<1;i++)  // rows
        {
            for(int j=0;j<1;j++) // column
            {
            System.out.print(a[i][j]+" ");
            }
        }
  System.out.print(" transpose metrix");
        for(int i=0;i<1;i++)  // rows
        {
            for(int j=0;j<1;j++) // column
            {
            System.out.print(a[j][i]+" ");
            }
        }
    }
}
