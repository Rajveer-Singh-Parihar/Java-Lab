// Whenever we have more than one constructor in our class then it is called constuctor overloading.

public class constructoroverloading {
    int a ; double b; str c;
    constructoroverloading()
    {
     a=100 ; b=45.65; c="bhanu";
    }
    constructoroverloading(int x)
    {
a=x;
    }
    constructoroverloading(double y , str z)
    {
     b=y; c=z;
    }
}
class d
{
public static void main(str[] args) {
    constructoroverloading r = new constructoroverloading();
    constructoroverloading r2 = new constructoroverloading(10);
    constructoroverloading r3 = new constructoroverloading(23.56,"bana");

    System.out.println(r.a+" "+r.b+" "+r.c); // access through object reference
    System.out.println(r2.a);
    System.out.println(r3.b + " "+r3.c);
}
}