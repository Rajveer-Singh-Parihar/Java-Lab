// Abstract class -  If a class extends an abstract class , then within the derived class you will have to provide the implementation (override) of the inherited abstarct method , otherwise the derived declared as abstract class .

public class abc4 { // if class abstarct then also code will compile.
    abstract public void sam() // A Abstract method
    public void tom(){
        System.out.println("Great");
    }
}
class bbb extends abc4{
    public void tiger(){
        System.out.println("Cool");
    }
    public void sam(){
        System.out.println("Whatever");// Here We providee the implementation of abstract methods so we dont need to declare class as abstarct.
    }
}
