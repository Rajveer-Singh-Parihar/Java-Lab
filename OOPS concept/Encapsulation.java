// HIDING THE INTERNALS OF AN OBJECT.- So Obejct Stays in valid State(BENEFITS)
// Data Hiding is encapsulation
// binding data and member function together in Single Unit.

class Bulb{
private int wattage;// to every non-static method of the class a this pointer is provided by the Compiler.
public void setWattage(int wattage)// this pointer sotres the address of an object for which the method has been called/
{
this.wattage = wattage;
}
public int getWattage()
{
    return this.wattage;
}
}
class eg7psp{
    public static void main(String args[]) {
        Bulb b1 , b2;
        b1 = new Bulb();
        b2 = new Bulb();
        b1.setWattage(60);
        b2.setWattage(100);
        System.out.println("wattage is :"+b1.getWattage());
        System.out.println("Wattage is:"+b2.getWattage());

    }
}