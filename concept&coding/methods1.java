/*
 METHODS JAVA -> Method is group/block of code which take input from the user , processed it and give output.
 -> it runs only when it called.
 -> we can create method inside the class.

-> types of method
1] - PREDEFINED METHODS = print(); , sqrt();,sort();,nextint(); etc.
2} - USERDEFINED METODS = add() , sum() , ml() , show()

Syntax :- return-type function_name(-----)
{
// statement
}

ADVANTAGE - 1] decrease line of code 
          2] redability
          3] Repetation 


RULES OF METHOD DECLARATION - 1] Defination 2]Calling 
 */

public class methods {
   public static  void Add()  // static 
    {
        int a=10,b=20;
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        methods r = new methods();
        r.Disp();
        methods.Add(); // static method class ke name se call ho jate hai
    }
    void Disp()
    {
     System.out.println("Learn Coding");
    }
}
