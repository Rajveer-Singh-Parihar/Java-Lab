public class staticnonsmethods {
    int a=10;
    static int b=20;
    public static void main(str[] args) {
        staticnonsmethods r = new staticnonsmethods();
        r.Disp();
        staticnonsmethods.show();

    }
    static void show() // to create static method we need static keyword
    {
         System.out.println(b); // we can access on ly static varible 
    }
    void Disp() // to create non static method we dont need any static keyword
    {
        System.out.println(a+" "+b); // we can access both variable static and non static .
    }
}
