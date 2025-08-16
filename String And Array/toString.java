class kite{
    public String toString(){ // Override tpString because this is object to String class
        return "God is Great";
    }
}
class toy{ // do not override because it class toString

}
class Student{
    private int rollnumber;
    private String name;
    public void setRollnumber(int rollnumber){
        this.rollnumber = rollnumber;
    }
    public int getRollnumber(){
        return this.rollnumber;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public String toString(){
        return "rollNumber:" +  this.rollnumber + "name :"+this.name;
    }
}
public class toString {
    public static void main(String[] args) {
        kite k = new kite();
        System.out.println(k);
        String p = "Cool";
        System.out.println(p);
       // Toy t = new toy();
       // System.out.println(t);
        Student s1  = new Student();
        s1.setRollnumber(101);
        s1.setName("Rajveer");
        Student s2 = new Student();
        s2.setRollnumber(102);
        s2.setName("Shivraj");
        System.out.println(s1);
        System.out.println(s2);
    }
}
// AS WE KNOW THAT GOD IS GREAT IS sTRINGFIED vERSION OF OBJECT TYPE KITE . WE HAVE REDEFINED tostring IN STUDENT CLASS WHICH PRODUCE 
// STRINGIFIED VERSION OF STUDENT TYPE OBJECT