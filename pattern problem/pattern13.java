public class pattern13 {
    public static void main(str[] args) {
        char i,j,count=65;
        for(i='A';i<='E';i++) // rows i=65 i<=69
         {
            for(j='A';j<=i;j++) // column  j=65 j<=i
            {
               System.out.print(count);
               count++;
            }
            System.out.println("\n");
        }
    }
}
