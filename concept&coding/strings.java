/*
 STRINGS JAVA -> Java strings are object that allows us to store sequence of character which may contain alpha numeric value 
enclosed with in double quotes ("raja ram2").
            
NOTE -: 1] Strings are immutable in java .
2] it contains method that can perform certain operations on string (concat(),equals(),length()etc..).

THERE IS MAINLY TWO WAYES TO CREATE STRING OBJECT :-
- STRING LITERAL
- NEW KEYWORD

 */


public class strings {
    public static void main(str[] args) {
        str a = "ankit"; // literal
        System.out.println(a);
        str b = "ankit"; // literal - string pool me value store hogi
        System.out.println(b);

       // cant concat because same name present -- a.concat("kumar");
       a = a.concat("kumar"); // we can concat which string we want to concat
        System.out.println(a); 
    }
}

/*
 NEW KEYWORD KA CONCEPT 
 class a{
 public static void main(String[] args){
 String a = new String("ankit"); - value heap memory me store hogi
 System.out.println(a)
 String b = new String("ankit");
 System.out.println(b)

 -- a.concat("kumar"); ---
 a=a.concat("kumar"); - a me change karna hai
 System.out.println(a);

 }
 }
 */
