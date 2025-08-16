import java.util.Scanner;
public class dyanamicarray {
    public static void main(str[] args) {
        int size , i;
        Scanner r = new Scanner(System.in);
        System.out.print("ENTER THE SIZE OF ARRAY");
        size = r.nextInt();
        int a[] = new int[size]; // to creatte array object new is used

        for(i=0;i<size;i++){
            a[i] = r.nextInt();
        }
        System.out.println("printed array elements");
        for(i=0;i<size;i++){
            System.out.println(a[i] + " ");
        }
    }
}
