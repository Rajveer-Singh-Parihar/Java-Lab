public class pattern9 {
    public static void main(str[] args) {
        int i,j,k;
        for(i=1;i<=5;i++){
            for(j=5;j>i;j--) // j=3 j>1 j=2 j=1 "   "
            {
System.out.print(" ");
            }
            for(k=1;k<=2*i-1;k++) // k =1 2*2-1 4-1 =3 3*2-1 - 5
            {
System.out.print("* ");
            }
            System.out.println("\n");
        }
    }
}
