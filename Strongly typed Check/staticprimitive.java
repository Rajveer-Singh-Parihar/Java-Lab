class aaa{

}
class bbb {
    // following 9 are the object Variables.
    // Object Variables is implicitly assigned a (Default Value) , if not final
     static private long a; // default alue 0
     static private int b;  // default value 0
     static private short c; // default value is zero
     static private byte d; // default Value 0
     static private double e; // default Vaue 0
     static private float f; // default value 0.0f
     static private char g; // default value is ((char))0 NULL SPACE
     static private boolean h; // default Value False
    static private aaa i; //default Value of pinter is NULl

    public void sam(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println("["+g+"]"); // gives [] - null Space
        System.out.println(h);
        System.out.println(i);
    }

}
public class staticprimitive {
    public static void main(String[] args) {
        bbb b = new bbb();
        b.sam();
    }
}
