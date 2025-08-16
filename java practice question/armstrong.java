import java.util.Scanner;
public class armstrong { // 153 ---> (1*1*1 +5*5*5 +3*3*3) - 153 then it is an armstrong number
    public static void main(str[] args) {
        int n,rem,arm=0,c;
        System.out.println("Enter Any number");
        Scanner r = new Scanner(System.in);
        n=r.nextInt(); // 153
        c=n; // 153

        while(n>0){// 153>0
            rem=n%10;  // 153%10 -3    15%10 -5  1%10 -1 
            arm=(rem*rem*rem)+arm; // 27+0 125+27 152+1 153
            n=n/10;//153 15 1
        }
        if(c==arm)
        System.out.println("ArmStrong number");
        else
        System.out.println("Not ArmStrong Number");
    }
}
