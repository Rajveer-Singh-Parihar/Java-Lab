/*
 WHAT IS BLC -> if we have a class but inside a class we dont have main method then that class is called bussiness logic class.
 NOTE :- We Can use above Blc class inour all projects(ELC).

 WHAT IS ELC -> If we write the main method inside a class then the class is called executable logic class.
 class user1{
 
 psvm(string[] args)
 {
 ///////
 }
 }
 NOTE :- All elc and blc class kept in same folder .

 */

public class executable{
    int a,b,c,d;
    void input()
    {
        a=20; b=10;
    }
    void show()
    {
        c=a+b;
        d=a-b;
        System.out.println(c+" "+d);
    }

}
// we can craete another file and write the code multiplication and division.

/*
 class ankit{
 public static void main(String[] args)
 {
 executable r = new executable();
 r.input();
 r.show();
 }
 }
 */