import java.util.Scanner; // a[3] = 45 66 23    loc=1   a[3-1]=45
public class deletearr {
    public static void main(str[] args) {
        int size,loc,i;
        Scanner r = new Scanner(System.in);
        System.out.println("Enter Array Size");
        size=r.nextInt();

        int a[] = new int[size];
        System.out.println("Enter Array Elements");
        for(i=0;i<size;i++){
            a[i]=r.nextInt();
        }
        System.out.println("Enter Array Location");
        loc=r.nextInt();

        for(i=loc;i<size-1;i++){
            a[i] =a[i+1];
        }
        
        size--;
        for(i=0;i<size;i++){
            System.out.println(a[i]+" ");
        }
    }
}
