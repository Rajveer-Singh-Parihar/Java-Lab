import java.util.Scanner;
public class reversearr {
    public static void main(str[] args) {
        int a[] = new int[5]; // int b[] = new int [5] new array
        Scanner r = new Scanner(System.in);
        System.out.println("ENTER ELEMENTS IN ARRAY");

        for(int i=0;i<5;i++){
           a[i] = r.nextInt();
        }

        for(int i=0;i<5;i++){
            System.out.println(a[i] + " ") ; // 10,20,30,40,50
         }

         for(int i=5-1;i>=0;i--){ // b[i] = a[i]- sout (b[i]) - copy one value of array in another

            System.out.println(a[i] + " "); // 50,40,30,20,10
         }
         System.out.println(a.length); // lenght of arrray

    }
}
