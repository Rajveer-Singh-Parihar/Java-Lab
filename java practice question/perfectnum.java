import java.util.Scanner;
public class perfectnum {  // 6 ---> 1 2 3 4 5  = 1+2+3 - 6
    public static void main(str[] args) {
        int n,sum=0;
        System.out.println("Enter Any Number");
        Scanner r = new Scanner(System.in);
        n=r.nextInt(); // n=6
        
        for(int i=1 ; i<n; i++){ // 1<6 - i=1,2,3
            if(n%1==0){ // 1%6 ==0
                sum=sum+1; // 0+1+2+3 -6
            }
        }
        if(n==sum)
        System.out.println("PErfect NUmber");
        else
        System.out.println("Not Perfect Number");
    }
}
