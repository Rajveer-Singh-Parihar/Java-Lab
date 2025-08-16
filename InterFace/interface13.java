interface interface13 {
    public void sam();
}
class bbb{
    public void joy(){
        System.out.println("Great");
    }
}
class ccc extends bbb implements interface13{
    public void sam(){
        System.out.println("Great"); // it is correct first we extends then we have to implements
    }
}