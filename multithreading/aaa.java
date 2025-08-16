class multiOne implements Runnable{
    public multiOne()
    {
        Thread t;
        t = new Thread(this);
        t.start();
    }
    public void run(){
        for(int j=1001;j<=1050;j++) System.out.print(j + " ");
    }
}
class aaa {
    public static void main(String[] args) {
        multiOne a;
        a= new multiOne();
        for (int x=201;x<=250;x++){
            System.out.print(x+" ");
        }
    }
}