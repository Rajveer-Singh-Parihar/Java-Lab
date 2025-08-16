public class pattern3 {
    public static void main(str[] args) {
        int i,j;
        for(i=1;i<=5;i++) // row 1<=5 2<=5 3<=5 4<=5 5<=5
        {
            for(j=5;j>=i;j--)  // column  ***** /  ****/ ***/ ** /* 
            {
System.out.print("x ");
            }
            System.out.println("\n");
        }
    }
}
