import java.util.Scanner;
public class avgsub {
    public static void main(str[] args) {
        int a,b,c,d,e;
        System.out.println("Enter Marks of five subjects");
        Scanner r = new Scanner(System.in);
        a=r.nextInt();
        b=r.nextInt();
        c=r.nextInt();
        d=r.nextInt();
        e=r.nextInt();

        int sum = a+b+c+d+e;
        System.out.println("Addition of total marks = " + sum);
        double avg = sum/5.0;
        System.out.println("Average marks = "+ avg);
    }
}
