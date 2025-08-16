public class reverse1Str {
    public static void main(str[] args) {
        StringBuffer r = new StringBuffer("Rajveer"); //reevjaR
        System.out.println(r.reverse());

        StringBuilder ref = new StringBuilder("Rajveer"); //reevjaR
        System.out.println(ref.reverse());
    }
}
/*
 Class A {
 public static void main(String[]args)
 {
 int l;
 String r = "learn java";
 String r2 = "";
 l=r.length();  // 10
 for(i=l-1;i>=0;i--){ // 9 -8 -7
 r2=r2+r.charAt(i);
 }
 System.out.print(r2);
 }
 }
 */