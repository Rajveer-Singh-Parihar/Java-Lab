class CommanMedium{
    private int num;
    public void setnum(int num){
        this.num = num;
        System.out.println("produced :"+ this.num);
    }
    public int getnum()
    {
        System.out.println("consumed :"+ this.num);
        return this.num;
    }
}
class Producer extends Thread{
    private CommanMedium cmn;
    public Producer(CommanMedium cmn){
        this.cmn = cmn;
        this.start();
    }
    public void run(){
        int x;
        for(x=501;x<=550;x++){
            this.cmn.setnum(x);
        }
    }
}

class Consumer extends Thread
{
    private CommanMedium cmn;
    public Consumer(CommanMedium cmn){
        this.cmn = cmn;
        this.start();
    }
    public void run(){
        int e,j;
        for(e=1;e<=50;e++){
            j = this.cmn.getnum();
        }
    }
}

class Five {
    public static void main(String[] args) {
        CommanMedium cm = new CommanMedium();
        Producer p = new Producer(cm);
        Consumer c = new Consumer(cm);
    }
}
