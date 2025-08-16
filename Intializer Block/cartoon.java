class cartoon{
    public void crackAJoke(){
        System.out.println("Some Joke");
    } // if we remove cartoon class  then two line printed
}
class Main{
    public static void main(String gg[]){
        System.out.println("God is Great"); // this line is printed because java start executin from main
        cartoon c;
        System.out.println("Ujjain is the city of god"); // this two line is printed beacuse java throws error at runtime.
        c = new cartoon();
        c.crackAJoke();
    }
}