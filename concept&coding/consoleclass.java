/*
 Console is a predefined class that is availiable io package , it is used to get user input at runtime.(Security purpose)
 
 CONSOLE CLASS METHODS :- 1] Readline()  2] Readpassword()
- System console()
- import package 
- It is used for security purpose
- Syntax :- Console object_name = System.console();
 */
import java.io.*;
public class consoleclass {
    public static void main(str[] args) {

        str str; char ch[];
        Console obj = System.console();
        System.out.println("Enter user name");
       str = obj.readLine();
       System.out.println("Enter Password");
       ch =obj.readPassword();

       System.out.println("Username "+str);
       System.out.println("Password "+ch);
    }
}
