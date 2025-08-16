import java.util.Scanner;
public class searcharr {
    public static void main(str[] args) {
        int a[] = new int[5];  int  n ,count =0;
        Scanner r = new Scanner(System.in);
        System.out.println("ENTER ELEMENTS IN ARRAY");

        for(int i=0;i<5;i++){
           a[i] = r.nextInt();
        }

        for(int i=0;i<5;i++){
            System.out.println(a[i] + " ") ; 
         }
         System.out.println("Enter search elements");
         n = r.nextInt();
         for(int i=0;i<=5;i++){
            if(a[i]== n){
                count++;
            }
         }
         if(count>0)
            System.out.println("ITEM FOUND"+count+ " TIMES");
         else
         System.out.println("ITEM NOT FOUND ");

        }
    }
