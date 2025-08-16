abstract class abc3 {
    abstract public void sam(); // Abstract method 
    public void tom(){
        System.out.println("Great");
    }
}
 abstract class bbb extends abc3{ // there is three members in class SAM , TOM , TIGER - this code will Compile becuase class bbb implementing abstarct class and bbb is also an abstract class so this code will compile
    public void tiger(){
        System.out.println("Cool");
    }
}