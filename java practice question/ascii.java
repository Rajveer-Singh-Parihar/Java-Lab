import java.util.Scanner;
public class ascii {
    public static void main(str[] args) {   // input A-Z 65-90  ---- input a-z 97-122
        char ch;
        System.out.println("Enter any Character");
        Scanner r = new Scanner (System.in);
        ch = r.next().charAt(0);
        int a = ch;
        System.out.println("ASCII value of "+ch+ " is"+ a);
    }
}
