import java.util.Scanner;
public class insertarr {
    public static void main(str[] args) {
        int size,loc,item,i;
        Scanner r = new Scanner(System.in);
        System.out.println("ENTER A ELEMENTS IN ARRAY");
        size = r.nextInt();

        int a[] = new int[size+1]; // size array ka bada diya
        System.out.println("Enter Array Elemnts");
        for(i=0;i<size;i++){
            a[i]=r.nextInt();
        }
        System.out.println("Enter Array Location"); // 2
        loc=r.nextInt();
        System.out.println(" Enter NEw item"); // 100
        item=r.nextInt();

        for(i=size;i>loc;i--){
            a[i]=a[i-1];
        }

        a[loc] = item; // a[2] = 100
        size++;
        
        for(i=0;i<size;i++){
            System.out.println(a[i] + " ");
        }
    }
}
