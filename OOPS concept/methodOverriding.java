// MethodOverriding - When we redefined the method of Base class in derived class is known as method Overriding.
class Dog{
    public void Bark(){
        System.out.println("Bhow Bhow");
    }
    public void printName(){
        System.out.println("Tommy");
    }
}
class GermanShepard extends Dog{
    public void jump(){
        System.out.println("Jump Jump");
    }
    public void printName(){
        System.out.println("Bruno");
    }
}
class Main{
    public static void main(String args[]){
        GermanShepard gs;
        gs = new GermanShepard();
        gs.printName();
        gs.Bark();
        gs.jump();
    }
}