// Whenever we pass object reference to the constructor then it is called copy constructor.
// copy constructor copies one object  content to another object. 
public class copyconstructor {
    int a ; String b;
    copyconstructor()
    {
  a=20; b="banna";
  System.out.println(a+" "+b);
    }
  copyconstructor(copyconstructor ref) // passing the reference
  {
   a=ref.a;
   b=ref.b;
   System.out.println(a+" "+b);
  }
}
class b{
    public static void main(String[] args) {
        copyconstructor r = new copyconstructor();
        copyconstructor r2 = new copyconstructor(r);
    }
}
