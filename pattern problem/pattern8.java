public class pattern8 {
    public static void main(str[] args) {
        int i,j,k;
        for(i=1;i<=5;i++){
            for(j=5;j>i;j--) // j=3 j>1 j=2 j=1 "   "
            {
System.out.print(" ");
            }
            for(k=1;k<=i;k++) // k =1
            {
System.out.print("* ");
            }
            System.out.println("\n");
        }
    }
}


/* 
    * 
 *  *
*  *  *
 */