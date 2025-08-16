import java.util.Scanner;
public class rectangle {
    public static void main(str[] args) {
        int l,b,area;
        System.out.println("Enter valur for sides");
        Scanner r = new Scanner(System.in);
        l=r.nextInt();
        b=r.nextInt();

        area=l*b;
        System.out.println("Area of rectangle :"+area);

    }
}
