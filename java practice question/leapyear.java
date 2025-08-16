import java.util.Scanner;
public class leapyear {
    public static void main(str[] args) {
        // 1 century(100%=0 and 400%-0) 2000 2400
        // yearly (100%!=0 and 4%=0) 2020 2024
        int y ;
        System.out.print("Enter Any Year");
        Scanner r = new Scanner(System.in);
        y=r.nextInt();

        if(y%100==0 && y%400==0  || y%100!=0 && y%4==0){
        System.out.println("LEAP YEAR :");
        }
        else{
            System.out.println("NOT LEAP YEAR");
        }
    }
}
