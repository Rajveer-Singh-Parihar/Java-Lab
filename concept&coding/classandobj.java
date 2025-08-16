/*
 CLASS - class is a collection of objects and it doesnt take any space on memory , class is also called logical entity / blueprint.
 THERE MAINLY TWO TYPES 
 1] PRE DEFINED - (alredy defined) Scanner , console,,System , String etc 
 2] USER DEFINED -(a class which is created by java developer is called user defined class) dog , raj , kaaam , kaJ etc;

 OBJECT - Object is an instance of class that executes the class . Once the object is created , it takes space like other variable is memory.
 */

public class classandobj {
    int a=10; str b = "rajveer";
    void show()
    {
        System.out.println(a+" "+b);
    }
}
class test{
    public static void main(str[] args) {
        classandobj r = new classandobj(); // r is an object show we just access through object
    r.show();
    }
}