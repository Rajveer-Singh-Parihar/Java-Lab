import java.util.Scanner;
public class summetrix {
    public static void main(str[] args) {
        int a[][] = new int [2] [2];
        int b[][] = new int [2] [2];
        int c[][] = new int [2] [2];
        Scanner r = new Scanner(System.in);
        System.out.println("Enter the first metrix data");
        for(int i=0;i<2;i++){ // rows

            for(int j=0;j<2;j++){ // column
          a[i][j] = r.nextInt();
            }
        }
        
        System.out.println("Enter the secound metrix data");
        for(int i=0;i<2;i++){ // rows

            for(int j=0;j<2;j++){ // column
          b[i][j] = r.nextInt();
            }
        }

        System.out.println(" first metrix data \n");
        for(int i=0;i<2;i++){ // rows

            for(int j=0;j<2;j++){ // column
          System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println(" Secound metrix data \n");
        for(int i=0;i<2;i++){ // rows

            for(int j=0;j<2;j++){ // column
          System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
 

        System.out.println(" Sum of Two metrix \n");
        for(int i=0;i<2;i++){ // rows

            for(int j=0;j<2;j++){ // column
            c[i][j]=a[i][j]+b[i][j];
            System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }

    }
}
