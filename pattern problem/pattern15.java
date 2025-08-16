public class pattern15 {
    public static void main(str[] args) {
        int i,j;
        for(i=1;i<=5;i++){ // rows

            for(j=1;j<=i;j++){ // column
System.out.print(" * ");
            }
            System.out.println();
        }
        for(i=1;i<=4;i++){

            for(j=4;j>=i;j--){
System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
