public class pattern12 {
    public static void main(str[] args) {
        char i,j;
        for(i='A';i<='E';i++) // rows i=65 i<=69
         {
            for(j='A';j<=i;j++) // column  j=65 j<=i
            {
               System.out.print(j); // sout(i) - a bb ccc dddd eeee
            }
            System.out.println("\n");
        }
    }
}
