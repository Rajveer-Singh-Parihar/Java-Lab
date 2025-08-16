import java.util.Scanner;
public class table {
    public static void main(str[] args) {
        int num;
        System.out.print("Enter Any number");
        Scanner r = new Scanner(System.in);
        num = r.nextInt();

        for(int i=1 ;i<=10;i++){
            System.out.println(num+"*"+i+"="+num*i);
        }
    }
}
