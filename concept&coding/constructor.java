/*
 CONSTRUCTOR -> constructor is a special type of function or method whose name is same as class name.

 TYPES OF CONSTRUCTOR - 
 1] DEFAULT CONSTRUCTOR - IF WE DONT PASS ANY ARGUMENT THEN DEFAULT CONSTRUCOTR GETS CALLED AT THE TIME OF OBJECT CREATION.
  2] PARAMETERIZED CONSTRUCTOR - PASSING THE PARAMETERS
 
 */
class Student{
    int id;
    int age;

Student(int id , int age){
    this.id = id;
    this.age = age;
    System.out.println(" parameterized construcotr ");
}

Student()
{
    System.out.println("default construtor");
}
}
 public class constructor {
    public static void main(String[] args) {
        
        Student obj = new Student(5,45);
    }
}
