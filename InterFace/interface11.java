interface interface11 {
    public void sam();
}
class bbb implements interface11{
    public void sam(){
    System.out.println("Great");
    }
}
class ccc extends bbb{

}
class eg32psp{
    public static void main(String[] args) {
        interface10 a ;
        a=new ccc(); // correct because directly or indirectly implementing the interface
    }
}
