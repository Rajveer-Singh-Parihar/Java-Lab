// In java , it is possible to write a constructor as a private  but according to the rule we cant access private members outside the class.

public class privateconstructor {
    int a ; double b; str c;
    private privateconstructor()
    {
   a =10; b=34.33; c= "prithviraj";
   System.out.println(a+" "+b+" "+c);
    }
    public static void main(str[] args) { // we have to create object inside class only
        privateconstructor r = new privateconstructor();
    }
}
