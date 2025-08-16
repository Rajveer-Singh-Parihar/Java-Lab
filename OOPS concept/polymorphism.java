// POLYMORPHISM = Existence of a process in many forms  and which form get Executed depends on input.
// All the multiple forms should reside in a Single Unit.

class polymorphism {
    public void doSomething(int a , int b){
        System.out.println(a+b);
    }
    public void doSomething(int p , int q , int r){
        System.out.println(p+q+r);
    }
}
class eg8psp{
    public static void main(str[] args) {
        polymorphism p = new polymorphism();
        p.doSomething(70,60);
        p.doSomething(45,78,78);
    }
}
