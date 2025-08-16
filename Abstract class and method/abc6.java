public class abc6 {
    public void sam(){
        System.out.println("Great");
    }
}
class bbb extends abc6{
    public void tom(){
        System.out.println("Cool");
    }
}
class eg4psp{
    public static void main(String[] args) {
        abc6 a1;
        a1 = new abc6();
        a1.sam(); // this is corrrect
        a1.tom();// incorrect pointer ke birth ke time wo jisko pahchanta he marte dum tak unhi ko pehchane ga .

        bbb b1;
        b1 = new bbb();
        b1.sam();
        b1.tom();

        aaa a2;
        a2 = new bbb();
        a2.sam();
        a2.tom();// incorrect pointer ke birth ke time wo jisko pahchanta he marte dum tak unhi ko pehchane ga.

        bbb b2;
        b2 = new abc6();// incorect beccause derived ka pointer base ka address store nahi kar sakta - Bhalte ka pointer Bhalte ka address Store nahi kar sakta.
    }
}