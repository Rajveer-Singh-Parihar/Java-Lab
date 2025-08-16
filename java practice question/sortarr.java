import java.util.Scanner;
public class sortarr { // lets a[5] = 14 10 20 30 40 --> 10 14 20 30 40
    public static void main(str[] args) {
        int a[] = new int[5]; int temp;
        Scanner r = new Scanner(System.in);
        System.out.println(" ENTER ELEMNTS IN ARRAY");

        for(int i=0;i<=5;i++){
           a[i]=r.nextInt();
        }
        for(int i=0;i<=5;i++) // i=0
        {
            for(int j=i+1;j<5;j++){ // j=1 /2/3

           if(a[i]>a[j])  // 14>10
           {
            temp=a[i]; // temp =14
            a[i]=a[j]; //a[0] =10
            a[j]=temp; //a[1] = 14
           }
            }
        }
        for(int i=0;i<=5;i++){
        System.out.println(a[i]+" ");
         }
    }
}
