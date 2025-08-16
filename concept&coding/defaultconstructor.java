// A  constructor which does not have any parameter is called default constructor.

public class defaultconstructor {

    int a ; String b; boolean c;
    defaultconstructor() // dfconstructot
    {
     a=100; b="ankit"; c=true;
    }
    void disp()
    {
        System.out.println(a+" "+b+" "+c);
    }
}
class b{
   public static void main(String[] args) {
    defaultconstructor r = new defaultconstructor(); // intialized
    r.disp();
   }
}
