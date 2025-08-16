abstract class animal
{
    abstract public int getAge();
}
class donkey extends animal{
    public int getAge(){
        return 40;
    }
}
class monkey extends animal{
    public int getAge(){
        return 35;
    }
}
class lion{
    public void eat(animal a){
        int age = a.getAge();
        System.out.println(age);
    }
}
class zoo{
    public final static lion sherkhan = new lion();
}
public class animalplant {
    public static void main(String[] args) {
        donkey d = new donkey();
        monkey m = new monkey();
        zoo.sherkan.eat(d);
        zoo.sherkhan.eat(m);
        String r  = "hello";
        System.out.println(r);
    }
}
