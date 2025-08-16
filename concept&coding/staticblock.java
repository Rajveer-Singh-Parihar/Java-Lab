//  Static block is such kind of block in java which gets executed at the time of loading the .class file into JVM memory.
// it deals with the class
public class staticblock {
    static
    {
        System.out.println("learn coding"); // sabse pahle chalega
    }
    staticblock()
    {
        System.out.println("constructor at last me chalega");
    }
    {
        System.out.println("instance block 2nd number pe chalega");
    }
    public static void main(str[] args) {
        staticblock r = new staticblock();
    }
}
