public class Thorws {
   public static void DivisionDemo(int dividend,int divisor) throws ArithmeticException {
    System.out.println("The Result is :"+ dividend/divisor);
   }
   public static void main(String[] args) {
       DivisionDemo(10,0);
   }
}
