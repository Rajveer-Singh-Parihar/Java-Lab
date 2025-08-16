public class pattern7 {
    public static void main(str[] args) {
        int i,j;
        for(i=1;i<=5;i++) // raws
        {
            for(j=1;j<=5;j++) // column
            {
                if(i==1 || i==5 || j==1 || j==5)
            System.out.print("*");
            else
            System.out.print(" ");
            }
            System.out.println("\n");
        }
    }
}

