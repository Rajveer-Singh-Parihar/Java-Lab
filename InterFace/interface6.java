interface interface6 {
    public void sam(); // declare a method
    public int doSomething(int i);
}
class bbb implements interface6{ // incorrect - if we create any method inside a interface if want to implemets we need to provide its implementation or e\whether it should be decalre as abstract

}
abstract class ccc implements interface6{ // correct

}
class ddd implements interface6{ // correct
public void sam(){
    System.out.println("Whatever");
}
public int doSomething(int e){
    return e*e;
}
}