class aaa{
    public aaa(){
        System.out.println(" aaa Default Constructor");
    }
}
class cartoon{
    static {
        System.out.println("Cartoon Static Intitalizer Block");
    }
    public void crackAJoke(){
        System.out.println("Some Jokes");
    }
}
public class cartoon1 {
    public static void main(String[] args) {
        System.out.println("God is Great");
        aaa a = new aaa();
        cartoon c;
        System.out.println("Ujjain is the City of god");
        c=new cartoon();
        c.crackAJoke();
    }
}
