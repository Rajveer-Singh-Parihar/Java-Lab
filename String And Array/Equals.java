class bulb{
    private int wattage;
    public void setWattage(int wattage){
        this.wattage = wattage;
    }
    public int getWattage(){
        return this.wattage;
    }
    public boolean equals(Object e){
        if(!(e instanceof bulb)){
            return false;
        }
        bulb k;
        k = (bulb)e;
        if(this.wattage == k.wattage){
            return true;
        }
        else{
            return false;
        }
    }
}
public class Equals {
    public static void main(String gg[]){
        bulb b1 = new bulb(); // 2 different seprate object has been created 
        bulb b2 = new bulb();
        b1.setWattage(60);
        b2.setWattage(60);
        if(b1==b2){
            System.out.println("Same");
        }
        else{
            System.out.println("Not same"); // correct
        }
        if(b1.equals(b2)){
            System.out.println("Same");
        }
        else{
            System.out.println("not same"); // correct - because two differet memory address
        }
    }
}
