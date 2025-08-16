// 0 1  1 2 3  5 8 13 21
import java.util.Scanner;
class fibonacci1{
    public static void main(str[] args) {
        int term ,a=0 ,b=1,c;
        System.out.print("Enter Term");
        Scanner r = new Scanner(System.in);
        term = r.nextInt();  // 9

        for(int i=1;i<=term;i++){  // i=1.2.3.4.5..    i<=9 i++

            System.out.print(a + " ");  // 0 1 1 2
            c=a+b; // 0+1 = 1 1+1 =2
            a=b; // a=1
            b=c; // b=1
        }


    }
}