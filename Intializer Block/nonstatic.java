class aaa{ // non static initializer block
    {
        System.out.println("God IS GREAT");
    }
    aaa(){
        System.out.println("Default Constructor");
    }
    {
        System.out.println("Cool");
    }
    aaa(int p){
        System.out.println("Prameterized Constructor");
    }
    {
        System.out.println("Ujjain is the city of god");
    }
}
public class nonstatic {
    public static void main(String[] args) {
        aaa a1 = new aaa();
        aaa a2 = new aaa(10);
    }
}
