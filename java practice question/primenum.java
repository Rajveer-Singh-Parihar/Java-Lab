import java.util.Scanner;
public class primenum { // 7 -- prime number - a number divides by itself is called prime number
   public static void main(str[] args) {
    int n,count=0;
    System.out.println("Enter any number");
    Scanner r = new Scanner(System.in);
    n=r.nextInt(); // 3

    for(int i=1; i<=n; i++){ // i=1 2 3
        if(n%i==0){ // 3%1 3%2 3%3
            count++; // count 1 , 2
        }
    }
    if(count==2)
    System.out.println("Prime Number");
    else 
    System.out.println("Not Prime Number");
   } 
}
