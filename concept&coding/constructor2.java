/*
 CONSTRUCTOR - Constuctor is a special type of method whose name is same as class name .

 - the main purpose of construtor is initialize the object.
 - Every java class has a constructor . (default construcotr).
 - a constructor is automatically called at the time of object creation.
 - A constructor never contain any return type inclding void.

 TYPES OF CONSTRUCTOR - PRIVATE , DEFAULT , PARAMETERIZED , COPY .
 */
public class constructor {
    int a ; String name;
    constructor() //this is construcotr whose name is same as class name
    {
    a=0;
    name = null;
    }
    void show()
    {
        System.out.println(a + " "+ name);
    }
}
class b {
    public static void main(String[] args) {
        constructor r = new constructor(); // constructor is called 
        r.show(); // we to call by object because shoe is normal method 

    }
}