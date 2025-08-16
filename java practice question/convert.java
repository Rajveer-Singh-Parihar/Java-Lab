import java.util.Scanner;
public class convert {
    public static void main(str[] args) {
        char ch ,ch2;
        System.out.print("Enter any character :");
        Scanner r = new Scanner(System.in);
        ch=r.next().charAt(0);

        if(ch>='A' && ch<='Z'){
            ch2= Character.toLowerCase(ch);
            System.out.println("Lower Case :" + ch2);
        }
        else{
            ch2= Character.toUpperCase(ch);
            System.out.println("Upper Case :" + ch2);
        }
    }
}
