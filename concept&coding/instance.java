/*
 INSTANCE BLOCK IS SIMILAR  TO METHOD WHICH HAS NO NAME , IT CAN BE WRITTEN INSIDE A CLASS ONLY BUT NOT INSIDE A METHOD.

 - it always execuited before the constructor.
 - We can use variable only inside the instance block not method.
 - we write time consuming code inside the instance block like - JDBC Connectivity.
 */
public class instance {
    int a,b;
    instance() // constructor
    {
    a=30; b=40;
    System.out.println(a+" "+b); // fir constructor chalega
    }
    {  // instance block
      a=10 ; b=30;
      System.out.println(a+" "+b); // sabse pahle instance block output dega
    }
}
class b
{
    public static void main(String[] args) {
        instance r = new instance();
    }
}