 class Dog {
    int License_id;
    str name;
    public void eat() // methods - function created inside the class then it is called method
    {
        System.out.println(name + "eats");
    }
}
public class methods{
    public static void main(str[] args) {
        Dog dog1 = new Dog();
        dog1.name = "Bruno";
        dog1.eat();
        
    }
}