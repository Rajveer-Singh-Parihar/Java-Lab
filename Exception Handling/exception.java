//  An exception is unexcepted / unwanted / abnormal situation that occured at runtime is called exception.
// Disrupt the normal flow of program.

public class exception {
    public static void main(String[] args) {
        int x,y,z;
        x=10;
        y=0;
        z=x/y;
        System.out.println(z);
        System.out.println("thank You");
    }
}

/*
 EXCEPTION HANDLING IN JAVA IS MECHANISM TO HANDLE RUNTIME ERRORS, ENSURING THE NORMAL GLOW OF THE PROGRAM.
 THERE IS MAINLY TWO TYPES OF EXCEPTION .
 1] CHECKED EXCEPTION - CHECKED AT COMPILE TIME (IO EXCEPTON , SQLException)
 2] UNCHECKED EXCEPTION -  CHECKED AT RUNTIME(ARITHMETIC , NULLL POINTEREXCEPTION)

 IN JAVA OBJECT IS THROWABLE 
 THROWABLE GENRATES EXCEPTION AND ERRORS 
 EXCEPTIoN - RUNTIME(ARITHMETIC ,ARRAYINDEXOUTOFBOUND,NUMBER FORMAT) /IO EXCEPTION(SQLEXCEPTION,CLASSNOTFOUND,FILENOTFOUND)
 ERRRORS  - STACK OVERFLW ERROR /OUT OF MEMORY ERROR / LINKAGE ERROR / IO ERROR
 */

 // thorwable is parent class 