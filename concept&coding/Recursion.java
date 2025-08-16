/*
 RECURSION JAVA -> A method that calls itself is called recursive method , and this technique is known as recursion.

 Syntax :- return-type method name(....)  - Argument
         {
           method - name(....)    - Argument
           }

 */
public class Recursion {
    public static void main(str[] args) {
        Recursion r = new Recursion();
      int a =  r.sum(10); 
      System.out.println(" Sum of N natiural Numbers :"+a); // 55
    }
    int sum(int b) // 10
    {
        if(b>0) // 10>0
        {
            return b+sum(b-1); // 10+9+8+7+6+5+4+3+2+1 = 55
        }
        else{
            return 0;
        }
    }
}
