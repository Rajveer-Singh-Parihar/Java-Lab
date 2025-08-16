import java.util.Scanner;
public class metodss {
    int n1,n2;  int add, sub,multi,div; // we can use both variable anywhere
       public static void main(str[] args) {
    metodss ref = new metodss();
    ref.input();
    ref.process();
    ref.output();
   } 
   void input()
   {
    Scanner r = new Scanner(System.in);
  System.out.println("ENTER two Number");
  n1=r.nextInt();
  n2=r.nextInt();
   }
   void process()
   {
    add=n1+n2;
    sub=n1-n2;
    multi=n1*n2;
    div = n1/n2;
   }
   void output()
   {
System.out.println("Sum of Two NUmbers" + add);
System.out.println("Substration of Two NUmbers" + sub);
System.out.println("Multiplication of Two NUmbers" + multi);
System.out.println("divisin of Two NUmbers" + div);
   }
}
