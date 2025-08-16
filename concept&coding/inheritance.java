/*
 INHERITANCE - WHEN WE CONSTRUCT A NEW CLASS FROM EXISTING CLASS IN A SUCH A WAY THAT THE NEW CLASS ACCESS ALL THE FEATURES AND PROPERTIES OF EXISTING CLASS CALLED INHERITANCE.
 - WHEN ONE CLASS ACCESS THE PROPERTY OF ANOTHER CLASS IS CALLED INHERITANCE.
 - IN JAVA EXTENDS KEYWORD IS USED TO PERFORM INHERITANCE .
 - IT PROVIDES CODE REUSABILITY.
 - WE CANT ACCESS PRIVATE MEMBERS OF CLASS THROUGH INHERITANCE.
 - A SUB CLASS CONTAINS ALL THE FEATURES OF SUPER CLASS . SO WE SHOULD CREATE THE OBJECT OF SUB CLASS.
 - METHOD OVERRIDING ONLY POSSIBLE THROUGH INHERITANCE.

 TYPES : 1]Single / Simple inheritance 
 2] MULTI - LEVEL INHERITANCE
 3] MULTIPLE INHERITANCE 
 4] HIERARCHICAL INHERITANCE
 */


//SIMPLE INHERITANCE NOTHING BUT WHICH CONTAIN ONLY ONE SUPER CLASS AND ONLY ONE SUB CLASS IS CALLED SIMPLE INHERITANCE
public class inheritance {
    int roll,marks;
    str name;
    void input()
    {
        System.out.println("Enter roll  name and Marks :");
    }
}
class ankit extends inheritance // sub class extend super
{
    void disp()
    {
        roll=1; name="ankit"; marks=89;
        System.out.println(roll+" "+name+" "+marks);
    }
    public static void main(str[] args) {
        ankit r = new ankit();
        r.input();
        r.disp();
    }
}
