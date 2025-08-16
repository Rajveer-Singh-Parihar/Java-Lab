/*                            ARRAYS METHODS  -  SORT()  - EQUALS () - COPYOF()            */

import java.util.Scanner;
import java.util.Arrays;
public class arraym2 {
    public static void main(str[] args) {
        int a[] = new int[5];
        Scanner r = new Scanner(System.in);
        System.out.println(" enter data in array");

        for(int i=0;i<a.length;i++){
            a[i]=r.nextInt();
        }
        Arrays.sort(a);
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]+" ");
        }
    }
}

/*
 import java.util.Scanner;
import java.util.Arrays;
public class arraym2 {
    public static void main(String[] args) {
        int a[] = new int[5];
        int a2[]= new int [5];
        Scanner r = new Scanner(System.in);
        System.out.println(" enter data in array");

        for(int i=0;i<a.length;i++){
            a[i]=r.nextInt();
        }

        Sysstem.out.println("Enter data in Array2");
        for(int i=0;i<a2.length;i++)
        {
        a[i]=r.nextInt();
        }

      boolean b = Arrays.equals(a,a2);
      System.out.println(" kya dono array equal hai :"+ b)
 */

 /*
  public class arraym2 {
    public static void main(String[] args) {
        int a[] = new int[5];
        int a2[]= new int [5];
        Scanner r = new Scanner(System.in);
        System.out.println(" enter data in array");

        for(int i=0;i<a.length;i++){
            a[i]=r.nextInt();
        }

        int a2[] =Arrays.copyof(a,5);
        system.out.println(" data in array 2");
        for(int i=0;i<a.lenght;i++){
        system.outprintln(a2[i] + " ");
        }
  */