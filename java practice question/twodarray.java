// matrix form me data show karega
import java.util.Scanner;
class twodarray{
    public static void main(str[] args) {
        int a[][] = new int[2][2];
        Scanner r = new Scanner(System.in);
        System.out.print(" Enter Array Elements");
         for(int i=0;i<2;i++) // rows
         {
            for(int j=0;j<2;j++) // columns
            {
            a[i][j] = r.nextInt();
            }
         }
 System.out.println("matrix \n");
         for(int i=0;i<2;i++) // rows
         {
            for(int j=0;j<2;j++) // columns
            {
            System.out.print(a[i][j]+ " ");
            }
            System.out.println();
         }
    }
}