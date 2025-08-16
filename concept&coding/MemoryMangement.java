/*
 THERE ARE MAINLY TWO TYPES OF MEMORY(RAM):-
 - STACK 
 - HEAP
 Both stack and heap are created by jvm and stored in RAM.

 STACK MEMORY :
 - Store Temporary Variables and Separate memory block for methods.
 - Store Primitvie data types.
 - Store References of the heap object
 . Strong reference 
 . Weak reference
 . soft refrence
 - Each thread has its own stack memory.
 - Variables witihn a scope is only visible and as soon as any variable goes out of the scope ,it get delelted from the stack (in LIFO order).
 - When Stack memory goes full , it throws "java.lang.StackOverflowError".

 HEAP MEMORY :
 -Store Objects.
 - There is no order of allocating the memory.
 - Garbage collector is used to delete the unreferenced objects from the heap.
 . Mark and Sweep Algorithm
 -TYPES OF GARBAGE COLLECTOR
 . Single GC
 . Parallel GC
 . CMS(concurrent Mark Sweep).
 . G1
 - Heap Memory is shared with all the threads.
 - Heap Memory contains the String Pool.
 - When Heap memory goes full , its throws " java.lang.OutofMemoryError".
 - Heap memory further divided into :
 .Young Genration(minor GC happens here)
 . EDEN
 . SUrvivor
 -OLD/Tenured Genration (Major GC happens here).
 - Permanent Genration./

 */



 /*
  GARBAGE COLLECTOR -> Mark and Sweep algorithm.
  version of GC ;- 1] PARALLEL GC 2] SERIAL GC 3] CONCURRENT MARK AND SWEEP 4] G1 GC
  - used to remove the memory from the heap.
  - the world stop when garbage collector runs .(because it stop the runnig of program).
  */
