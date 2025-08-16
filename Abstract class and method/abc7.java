public class abc7 {
    public void sam(){
        System.out.println("Great");
    }
    public void tom(){

    }
}
class bbb extends abc7{
    public void tom(){
        System.out.println("Cool");
    }
}
 class Main{
    public static void main(String[] args) {
        abc7 a ;
        a= new abc7();
        a.sam();
        a.tom();
    }
}
