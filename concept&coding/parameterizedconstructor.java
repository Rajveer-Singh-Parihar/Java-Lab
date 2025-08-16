// A constructor through which we can pass one or more parameters is called parameterized constructor.
public class parameterizedconstructor {
    int x,y;
    parameterizedconstructor(int a ,int b){ //parameterized
      x=a; y=b;
    }
    parameterizedconstructor(int a ,String b){ //parameterized
        System.out.println(a+" "+b);
      }
    void show()
    {
        System.out.println(x+" "+y);
    }
}
class b{
    public static void main(String[] args) {
        parameterizedconstructor r = new parameterizedconstructor(100, 200);
        parameterizedconstructor r = new parameterizedconstructor(100, "rajveer");
        r.show();
    }
}
