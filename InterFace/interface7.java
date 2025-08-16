interface interface7 {
    public void sam();
    public int doSomething(int i);
}
interface bbb{
    public void tiger();
}
class ccc implements interface7,bbb{
    public void sam(){
        System.out.println("Great");
    }
    public int doSomething(int e){
        return e*e;
    }
    public void tiger(){
        System.out.println("Great");
    }
    public void lion(){
        System.out.println("I am cool");
    }
}
class Main{
    interface7  a; // POINTER KE BIRTH KE TIME WAH JINH ME,BER KO JANTA HAI MARTE DUM TAK UNHE KO JANEGA
    a = new  ccc();
    a.sam();
    System.out.println(a.doSomething(23));
    bbb b; // poniter ke birth ke time pe jinh member ko pahcahne ga marte dum tak unhe ko pahchane ga
    b = new ccc();
    b.tiger();
}