// program - a program is set of instruction 

/*
 WHAT IS EXCEPTION - unexpected event or exceptional situation

 - IT is an event , that occurs during the execution of the program.
 - it will disrupt your program normal flow.
 - it creates the exception object , which contains information about the error like 
 . its type of exception and message
 . Stack trace etc.
 - Runtime system use this exception object and find the class which can handle it.

 TYPES OF EXCEPTION
 - CHECKED EXCEPTION / COMPILE TIME EXCEPTION -> compiler verfies them during the compile time of the code and if not handle properly , code compilation will fail.
 - UNCHECKED EXCEPTION / RUN TIME EXCEPTION -> these are exception which occures during runtime and compiler not forcing us to handle them.

 LETS TALK ABOUT NOW , HOW TO HANDLE THE EXCEPTION
 USING : try,catch,finally,throw,throws

 1]TRY/CATCH
 - try block specify the code which can throw exception.
 - try block is followed either by catch block or finally block
 - catch block is used to catch all the exception which can be thrown in the try block.
 - multiple catch block can be used.

 2] TRY/CATCH/FINALLY OR TRY/FINALLY
 - finally block can be use after try or after catch block.
 - finally block will always get executed , either if you just return from try block or catch  block
 - at most , we can add only 1 finally block.
 - mostly used for closing the object ,adding logs etc.
 - if jvm related issues like out of memory , system shut down or process is forcefully killed . then finally block do not get executed.

 3]THROW:
- It is used to throw a new exception.
- to re-throw the exception.
 
WHY WE NEED TO TO HANDLE THE EXCEPTION
- it makes our code clean by separating the error handling code from regular code.
- it allows program to recover from the error .
- it allows us to add more information , which support debugging 
- it improves security , by handling the sensitive information.

DIS - ADVANTAGE -> Exception handling is little expensive , stack trace is huge and it is not handled or handled at parent class6
 */

public  class exceptione{
    public static void main(str[] args) throws Exception{
        int arr[] = { 1,2,3,4,5,6};
        System.out.println(arr[1]);
        try {
            System.out.println(arr[-1]);
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println(arr[0]); // kuch bhi ho yeh code chalegA HE chalega
        }
    }
    static void myException() throws Exception{ // exception ko fakta hai
        throw new Exception("something went wrong !!"); // new exception 
    }
}