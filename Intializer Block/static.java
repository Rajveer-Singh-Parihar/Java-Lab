class aaa{ // Static initalizer block
    {
        System.out.println("God IS GREAT");
    }
    static {
        System.out.println("Static initalizer block 1");
    }
    aaa(){
        System.out.println("Default Constructor");
    }
    static{
        System.out.println("Static initalizer block 2");
    }
    {
        System.out.println("Cool");
    }
    aaa(int p){
        System.out.println("Prameterized Constructor");
    }
    static{
        System.out.println("Static initalizer block 3");
    }
    static{
        System.out.println("Static Intializer Block 4");
    }
    {
        System.out.println("Ujjain is the city of god");
    }
}
public class static{
    public static void main(String[] args) {
        aaa a1 = new aaa();
        aaa a2 = new aaa(10);
    }
}
