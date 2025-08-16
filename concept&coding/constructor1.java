public class constructor{
    int rollno;
    String names;
    float marks;

        constructor(int roll, String naam,float mark){
            rollno = roll;
            names = naam;
            marks = mark;
    }
    public static void main(String[] args) {
        constructor raj = new constructor(32, "RAJVEER", 21);
        System.out.println(raj.rollno);

    }
}

