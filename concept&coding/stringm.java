public class stringm {
    public static void main(str[] args) {
        str a = "ANKIT";
        str b =  "rahul";

        System.out.println(a.toLowerCase());
        System.out.println(b.toUpperCase());

        System.out.println(b.concat(a));
        System.out.println(b.length());


        str c = "      Ankush     ";
        str d = "";
        System.out.println(c.trim()); // to remove both side space
        System.out.println(d.isEmpty()); // kya string khali hai

        System.out.println(b.charAt(2));// 2 no pe konsa string hai
        System.out.println(a.indexOf('K')); // index number of k
        System.out.println(b.equals(a));
        System.out.println(b.replace('r','b'));
    }
}
