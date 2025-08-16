import java.util.Scanner;
public class sumarr {
    public static void main(str[] args) {
        int a[] = new int[5];  int sum =0;
        Scanner r = new Scanner(System.in);
        System.out.println("ENTER ELEMENTS IN ARRAY");

        for(int i=0;i<5;i++){
           a[i] = r.nextInt();
        }

        for(int i=0;i<5;i++){
            System.out.println(a[i] + " ") ; 
            sum = a[i] + sum;
         }
System.out.println("\n addition of Array element" + sum); // 150
        }
    }
