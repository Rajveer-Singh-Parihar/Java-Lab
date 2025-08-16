public class pattern11 {
    public static void main(str[] args) {
        int i,j,count=0;
        for(i=1;i<=5;i++)  // rows 
        {
            for(j=1;j<=i;j++) // column
            {
                count++;
                System.out.println(count+ " "); // 1 23 456 78910 1112131415         
                 }
            System.out.println("\n");
        }
    }
}
