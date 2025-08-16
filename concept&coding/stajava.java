public class stajava{
    static int a=4;
    static int b;
    static {
        System.out.println("I AM IN STATIC BLOCK");
        b=a*5;
    }
    public static void main(str[] args) {
        @SuppressWarnings("unused")
        stajava obj = new stajava();
        System.out.println(stajava.a+" "+stajava.b);
    }
}