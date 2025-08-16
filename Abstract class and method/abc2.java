abstract class abc2 {
    abstract public void sam();
    public void tom(){
        System.out.println("Great");
    }
}
class bbb extends abc2{ // there is three members in class SAM , TOM , TIGER - this code will not Compile becuase class bbb is not abstract
    public void tiger(){
        System.out.println("Cool");
    }
}