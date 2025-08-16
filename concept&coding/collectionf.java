/*
 COLLECTION AND FRAMEWORK
 - Added in java version 1.2
 - Collection is nothing but a group of objects.
 - Present java.util. package.
 - Framework provide us the architecture to manage these "group of objects" i.e add,update,delete,search etc.

 WHY DO WE NEED COLLECTION FRAMEWORK
 - prior to jcf , we have array , vector , hash tables etc.
 - But problem with that is , there is no common interface , so its difficult to remember the methods for each.
 - methods - size() ,isEmpty(),contains(),toArray(),add(),remove(),addAll(),removeAll(),clear(),equals(),stream()and parallel stream() . iterator()

 DIIFFERENCE BETWEEN COLLECTION AND COLLECTIONS

 COLLECTION IS PART OF JAVA COLLECTION FRAMEWORK ,AND ITS AN INTERFACE , WHICH EXPOSE VARIOUS METHODS WHICH IMPLEMENTED BY VARIOUS COLLECTION 
 CLASSES LIKE Arraylist ,Stack,LinkedList etc.

 COLLECTIONS IS A UTILTIY CLASS AND PROVIDE STATIC METHODS , WHICH ARE USED TO OPERATE ON COLLECTION LIKE SWAPPING , SEARCHING , REVERSE ,COPY ETC.
 */


 /*
  HASHMAP : MAP PROPERTIES 
  - its an interface and its implementatins are:
   - HASHMAP :- do not maintains the order 
   - HASHTABLE :- synchoronized version of hashmap
   -LINKED HASHMAP :- Maintains the insertion order
   - TREEMAP :- sorts the data internally

- objects that maps keys to values .
- can not contain duplicate key.

  */

  /*
   STREAMS IN JAVA  - just like pipeline
   - We can consider Stream as pipeline through which our collection elements passes through.
   - While element passes through pipelines , it perform various application like sorting , filtering etc.
  - useful when deals with bulk processing (can do parallel processing).

  THREE STEPS : 1] CREATE STREAM 2] INTERMEDIATE OPERATION 3] TERMINAL OPERATION
   */