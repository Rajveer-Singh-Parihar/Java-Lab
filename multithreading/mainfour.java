class cmn{
    private String str;
 public void sam(String s){
        this.str=s;
        System.out.println(this.str);
        try{
            Thread.sleep(1000);
        }catch(InterruptedException e){
            System.out.println(e);
        }
        System.out.println(this.str);
    }
}
class bbb extends Thread{
    private cmn c;
    private String s;
    bbb(cmn c , String s){
        this.c = c;
        this.s = s;
        start();
    }
    public void run(){
    synchronized(this.c)
    {
        this.c.sam(this.s);
    }
    }
}

class mainfour {
    public static void main(String[] args) {
        cmn c = new cmn();
        bbb b1 = new bbb(c,"Hello");
        bbb b2 = new bbb(c,"boys");
        bbb b3 = new bbb(c,"girls");
    }
}
