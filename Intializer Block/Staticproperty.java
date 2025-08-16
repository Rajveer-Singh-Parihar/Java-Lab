// ONE COPY OF STATIC PROPERTY IS SHARED BY ALL OBJECTS
class aaa{
    private int x=203; // This is Aloowed IN java
    static private int y = 57; // this is also allowed in java
    
    public void sam(){
        System.out.println(x);
        System.out.println(y);
    }
    public static void tom(){ // here we cant print non static property in static method
        System.out.println(y);
    }
} 
public class Staticproperty { // in c++ aaa::y was required but in java this is not required
    public static void main(String[] args) {
        aaa.tom(); // in c++ aaa::tom();
    aaa a = new aaa();
    a.sam();
    a.tom();
    }
}
