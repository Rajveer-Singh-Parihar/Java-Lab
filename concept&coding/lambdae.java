/*
 WHAT IS FUNCTIONAL INTERFACE
 - IF  an interface contains only 1 abstract method , that is known as functional interface. (but we can have other methods)
- Also known as SAM interface (Single Abstract Method).
- @Functionalinterface keyword can be used at top of the interface (but its optional).

TYPES OF FUNCTIONAL INTERFACE
- CONSUMER - accept input doesnt produce output 
- SUPPLIER - no input but prpoduce output
- FUNCTION -accept one argument and produce a result
- PREDICT - accept input retrun boolean

HANDLE USE CASE WHEN FUNCTIONAL INTERFACE EXTENDS FROM OTHER INTERFACE.
use case 1 : Functional Interface extending NOn functional interface.
use case 2 : interface extending functional interface.
use case 3 : Functional interface extending other functional interface
 */

 /*
  WHAT IS LAMBDA EXPRESSION
  - Lambda expression is a way to implement the functional interface.
  BEFORE GOING INTO FURTHER INTO LAMBDA EXPRESSION . 
  LETS FIRST SEE:
  - USING IMPLEMETS KEYWORD.
  - USING ANONYMOUS CLASS .(MEANS CLASS WITHOUT NAME IS CALLED ANONYMOUS CLASS).
  - USING LAMBDA EXPRESSION.
  */