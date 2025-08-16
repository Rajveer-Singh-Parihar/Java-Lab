import java.util.Scanner;
public class square { //side*side
    public static void main(str[] args) {
        int side,area;
        System.out.println("Enter side of squre : ");
        Scanner r = new Scanner(System.in);
        side=r.nextInt();

        area=side*side;
        System.out.println("Area of square "+ area);
    }
}

