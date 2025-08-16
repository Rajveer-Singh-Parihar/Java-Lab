import java.util.Scanner;
public class mirrormetrix {
    public static void main(str[] args) {
        int a[][] = new int[2][2];
        Scanner r = new Scanner(System.in);
        System.out.print("Enter Array Data");

        for(int i=0;i<=1;i++)  // rows
        {
            for(int j=0;j<=1;j++)  // column
            {
            a[i][j] = r.nextInt();
            }
        }

        System.out.println("Array metrix");
        for(int i=0;i<=1;i++)  // rows
        {
            for(int j=0;j<=1;j++)  // column
            {
            System.out.print(a[i][j]+" ");
            }
        }

        System.out.println("Mirror  metrix");
        for(int i=0;i<=1;i++)  // rows
        {
            for(int j=1;j<=0;j--)  // column
            {
            System.out.print(a[i][j]+" ");
            }
        }
    }
}
