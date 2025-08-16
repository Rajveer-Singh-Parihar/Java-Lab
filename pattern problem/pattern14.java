public class pattern14 {
    public static void main(str[] args) {
        int i ,j,k;
        for(i=1;i<=5;i++) // rows
        {
            for(j=5;j>i;j--) // column
            {
System.out.print(" ");
            }
            for(k=1;k<=(2*i-1);k++)
            {
System.out.print("*");
            }
            System.out.println();
        }


        for(i=4;i>=1;i--) // rows
        {
            for(j=5;j>i;j--) // column
            {
System.out.print(" ");
            }
            for(k=1;k<=(2*i-1);k++)
            {
System.out.print("*");
            }
            System.out.println();
        }
    }
}
