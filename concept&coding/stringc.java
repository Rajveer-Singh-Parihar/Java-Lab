public class stringc {
    public static void main(str[] args) {
        str a = "lion";
        str b = "lion"; // "LION" - false  "Tiger" - false

        // String b = new String("lion"); - false alag tarike se object bante heto to false - equals me true 

        if(a==b){  //(a.equals(b))
System.out.println("true");
        }
        else{
System.out.println("False");
        }
    }
}
