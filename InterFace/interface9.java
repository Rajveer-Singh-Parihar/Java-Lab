interface interface9 {
    public void sam();
}
interface bbb{
    public void tiger();
}
interface ccc extends interface9,bbb{
    public void sunny();
}
/*
 interface ccc extends aaa,bbb{
 public void sam(); - we cant declare sam method inside an interface - because it will occured by some another interface
 }
 */