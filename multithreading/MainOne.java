class aaa extends Thread{
aaa (){
    start();
}
public void run(){
    for(int j=1001;j<=1050;j++) {
        System.out.println(j+" ");
    try {
        Thread.sleep(1000); // sleep for 1 secound
        
    } catch (InterruptedException e) {
        System.out.println(e);
    }}
}
}
class MainOne {
    public static void main(String[] args) {
        aaa a;
        a = new aaa();
        for(int x=201;x<=250;x++){
            System.out.println(x+"");
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
