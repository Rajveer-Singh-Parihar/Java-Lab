import java.util.Scanner;
public class circle { //pi 22/7  =3.14
    public static void main(str[] args) {
        final double PI=3.14,area;
        int r;
        System.out.println("Enter radius of circle : ");
        Scanner ref = new Scanner(System.in);
        r=ref.nextInt();

        area =PI*r*r;
        System.out.println("Area of circle "+ area);
    }
}
