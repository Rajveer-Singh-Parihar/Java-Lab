import java.util.Scanner;
public class salary {
    public static void main(str[] args) {
        int sal; double tax;
        System.out.print("Enter Salary :");
        Scanner r = new Scanner(System.in);
        sal = r.nextInt();

        if(sal<=10000){
            System.out.println(sal + "no tax bruda");
        }
        else if(sal>10000 && sal<=100000){
            tax = sal*0.10;
            System.out.println(sal +"  "+tax);
        }
        else{
            tax = sal*0.20;
            System.out.println(sal +"  "+tax);
        }
    }
}
