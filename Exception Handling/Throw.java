import java.util.Scanner;
public class Throw {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(age<18){
            throw new RuntimeException("Sorry you cant vote");
        }else{
            System.out.println("You Can Definately Vote Sir");
        }
    }
}
