class aaa extends Thread{
    public aaa(){
        start();
    }
    public void run(){
        for(int j=1001;j<=1050;j++) System.out.println(j+" ");
    }
}

class main {
    public static void main(String[] args) {
        aaa a;
        a = new aaa();
        for(int x = 201;x<=250;x++){
            System.out.println(x + " ");
        }
    }
}
