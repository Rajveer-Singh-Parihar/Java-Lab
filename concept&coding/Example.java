/*
 TYPES OF CLASSES 
 1] SINGLETON CLASS
 2] IMMUTABLE CLASS
 3] WRAPPER CLASS

 1] SINGLETON CLASS :- This class objective is to create only 1 and 1 object.

 - DIFFERENT WAYS OF CREATING SINGLETON CLASSES
 . Eager initialization 
 . lazy initialization
 . Synchronization block
 . Double Check lock (there is a memory issue , resolved through volatile instance variables)
 . Bill pugh solution 
 . Enum Singleton

 2] IMMUTABLE CLASS :- WE CAN NOT CHANGE THE VALUE OF AN OBJECT ONCE IT IS CREATED.
 
 - Declare class as 'final' so that it can not be extended.
 - All class members should be private. So that direct access can be avoided.
 - And class members are initialized only once using constructor.
 - there should not be any setter methods , which is genrally used to change the value.
 - just getter methods , and returns copy of the member variable
 - EXAMPLE : STRING , WRAPPER CLASS ETC.

 3] WRAPPER CLASS :-  JAVA IS AN OBJECT ORIENTED PRORAMMING BUT NOT PURE BECAUSE IT CONTAIN  PRIMITIVE[int ,char]DATATYPE.
 - there is a wrapper class for every primitive data type in java.
 - this encapsulate single value for the primitive data type.
 
 PRIMITIVE TYPE -> WRAPPER CLASS
 boolean -> Boolean
 byte    -> Byte
 char   -> Character
 short   -> Short
 int    -> Integer
 long   -> Long
 float  -> Float
 double -> Double

 USEFUL METHODS OF WRAPPER CLASS
 - valueoff()
 - parseXxx()
 - xxxValue()
 */
public class Example{
    public static void main(str[] args) {
        Integer.valueOf("123");
    }
}