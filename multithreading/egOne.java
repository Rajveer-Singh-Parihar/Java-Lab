interface workable{
    public void doSomething();
}
class aaa implements workable{
    private workable target;
    aaa()
    {
        target = this;
    }
    aaa (workable w){
    this.target = w;
}
public void doSomething(){
    // No Code
}

public void justDoIt(){
    target.doSomething();
}
}

class kkk implements workable{
    kkk(){
        aaa a = new aaa(this);
        a.justDoIt();
    }
    public void doSomething(){
        System.out.println(" DoSomething of class kkk");
    }
}
class ppp extends aaa{
    ppp(){
        justDoIt();
    }
    public void doSomething(){
        System.out.println(" do Something of class ppp");
    }
}
class egOne {
    public static void main(String[] args) {
        kkk k = new kkk();
        ppp p =  new ppp();

    
    }
}
