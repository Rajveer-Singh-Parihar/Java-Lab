import java.util.Scanner;
public class monthday {  // 1 --> January 31-DAay
public static void main(str[] args) {
    int n;
    System.out.print("Enter month number");
    Scanner r = new Scanner(System.in);
    n=r.nextInt();

    if(n==1){
        System.out.println("jan = 31 days");
    }
    else if(n==2){
        System.out.println("Feb = 28 days");
    }
    else if(n==3){
        System.out.println("mar = 31 days");
    }
    else if(n==4){
        System.out.println("ap = 30 days");
    }
    else if(n==5){
        System.out.println("may = 31 days");
    }
    else if(n==6){
        System.out.println("june = 30 days");
    }
    else if(n==7){
        System.out.println("july = 31 days");
    }
    else if(n==8){
        System.out.println("aug = 31 days");
    }
    else if(n==9){
        System.out.println("sep = 30 days");
    }
    else if(n==10){
        System.out.println("oct = 31 days");
    }
    else if(n==11){
        System.out.println("nov = 30 days");
    }
    else if(n==12){
        System.out.println("dec = 31 days");
    }
    else{
        System.out.println("invalid month number");
    }
}
}
