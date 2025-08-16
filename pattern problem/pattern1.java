
public class pattern1 {
    public static void main(str[] args) {
        pattern1(4);
    }
    static void pattern1(int n){

        for(int i=0;i<n;i++){

             for(int row=1;row<=n; row++){
                // for every row run the column

                for(int col=1;col<=row;col++);{
                    System.out.println("*  ");
                }
// when one row is printed , then  we need to add new line
         System.out.println();
             }
        }
    }
}
