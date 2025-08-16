public class methodoverriding {
    void run(){
        System.out.println("Vechicle is running");
    }
}
class bike extends methodoverriding{
    public static void main(str[] args) {
        bike obj = new bike();
        obj.run();
    }
}
