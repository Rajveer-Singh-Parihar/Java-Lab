import java.util.Scanner;
public class maximum {
    public static void main(str[] args) {
        int a,b;
        System.out.println("Enter Two Numbers");
        Scanner r = new Scanner(System.in);
        a = r.nextInt();
        b= r.nextInt();
        if(a>b){
            System.out.println(a);
        }
        else {
            System.out.println(b);
        }
    }
}
