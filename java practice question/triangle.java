import java.util.Scanner;
public class triangle { // s*s*s
    public static void main(str[] args) { 
        int a,b,c,sp; double area;
        System.out.println("Enter value for sides of triangle");
        Scanner r = new Scanner(System.in);

        a=r.nextInt(); // 12
        b=r.nextInt(); // 16
        c=r.nextInt(); // 20

        sp=(a+b+c)/2; //12+16+20 =48/2=24

       area=Math.sqrt(sp*(sp-a)*(sp-b)*(sp-c)); // 24*24-12*24-16*24-20 = 9216 - 96*96 - while cancling the square root one 96 get out - 96 ans

       System.out.println("Area of triangle" + area);
    }
}
