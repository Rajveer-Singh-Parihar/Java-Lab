// Constructor - A method whose name is identical to the class name and which doesnt have a return type is called a constructor .
// java supports 2 types of constructor 
// 1] Default Constructor 2] Parameterized Constructor
// If a Programmer doesnt provide a constructor then the compiler provides a default Constructor . if programmer provides a constructor then compiler dont provide any type of constructor.
class Bulb{
    private int wattage;
    public Bulb(){ // Default Constructor
        this.wattage = 60;
    }
    public Bulb(int wattage){ // Parameterized Constructor
        this.wattage = wattage;
    }
    public int getWattage(){
        return this.wattage;
    }
    public void SetWattage(int Wattage){
        this.wattage = wattage;
    }
}
class Main{
    public static void main(String args[]){
        Bulb b1 = new Bulb();
        Bulb b2 = new Bulb(100);
        System.out.println("Wattage :"+b1.getWattage());
        System.out.println("Wattage :"+b2.getWattage());
    }
} 
