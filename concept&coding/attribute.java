class Student{
 final str name = "manu"; // once we declare then its value cant  be change
 int rool_no; //  these three are attributes of class student 
 str address;
}
public class attribute{
    public static void main(str[] args) {
        Student std1 = new Student();
        std1.rool_no = 21;
        System.out.println(std1.rool_no);
        System.out.println(std1.name);

    }
}