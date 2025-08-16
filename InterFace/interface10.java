public interface interface10 {
    public void sam();
}
class bbb{
    public void sam(){
    System.out.println("Great");
    }
}
class eg32psp{
    public static void main(String[] args) {
        interface10 a ;
        a=new bbb(); // do not compile because bbb is not directly or indirectly implementing aaa
    }
}