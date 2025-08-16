import java.util.Scanner;
public class swap {
    public static void main(str[] args) {
        int a,b,temp;
        System.out.println(" Enter two numbers :");
        Scanner r = new Scanner(System.in);
        a=r.nextInt();
        b=r.nextInt();
      System.out.println("Before Swapping"+a+" "+b);


          temp=a; // temp=100
          a=b;  // a=200
          b=temp; //b=100
          System.out.print("After Swapping"+a+" "+b);

    }
}


/*
 without using temp
 a=a+b;  a=100+200 - a 300
 b=a-b;  b=300 -200 - b 100
 a=a-b;  a = 300-100 - a  200 
 a = 200 
 b=100
 */