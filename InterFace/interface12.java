interface interface12 {
    public void sam();
}
interface bbb extends interface12{
    public void tom();
}
class ccc implements bbb{
    public void sam(){
        System.out.println("sdsdf");
    }
    public void tom(){
        System.out.println("Great");
    }
}
class eg32psp{
    public static void main(String[] args) {
        interface12 a;
        a = new ccc();// correct because ccc is indirectly implementing interface aaa
    }
}