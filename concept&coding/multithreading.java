/*
 INTRODUCTION TO MULTITHREADING 
 PROCESS :- Process is execution of program.

.THREAD 
- Thread is known as lightweight process.
- Smallest sequence of instruction that are executed by CPU independently.
- 1 Process can have multiple threads.
- When a process is created , it start with 1 thread and that intial thread known as ' main thread ' from that we can create multiple threads to perform task concurrently.

.CODE SEGEMNT -> Contains the compiled bytecode(machine code of the java program).
.DATA SEGMENT -> Contains the global and static variables
.HEAP -> Object is created at runtime "new" keyword are allocated in the heap. thread can read and modify in the heap data.
. STACK -> Each thread has its own STACK . it manages , method calls , local variables.
.REGISTER -> Used to store some intermediate value.
.COUNTER -> it points to the instruction which is getting executed .increaments the counter after successful execution of instruction.

DEFINATION OF MULTI - THREADING

- Allows a program to perform multiple task(operation) at the same time.
- Multiple threads share the same resource such as memory space but still can perform task independently.

BENEFITS : 
- improve performance by task parallelism.
- Responsiveness
- Resource sharing

CHALLENGES :
- concurrency issues like deadlock , data inconsistency etc.
- Synchncronized overhead.
- Testing and debugging is difficult.
 */


 /*
  WHAT IS THREAD POOL
  - It`s collection of threads (aka workers) which are availiable to perform the submitted task.
  - once task completed , workers thread get back to Thread Pool and wait for new task to assigned.
  - Means Threads can be reused

  ADVANTAGE OF THREAD
  - Thread creation time can saved.
  - Overhead of managing the thread lifecycle can be removed.
  - Increased the performance.

  THREADPOOL EXECUTOR 
  - It's helps to create a customizable ThreadPool.
  PHASES :
  1] RUNNING -> Executor is in running state and submit() method will be used to add new task.

  2] SHUTDOWN -> Executor do not accept new tasks but continue to process existing tasks  , once existing tasks finished  , executor moves to terminate state.
  - method is used shutdown().

  3] STOP -> Executor do not accept new tasks .
  - Executor forceflly stops all the tasks which are currently existing.
  - And Once fully shutdown , moves to terminate state.
  - Method used shutdownNow().

  4] TERMINATED -> End of life for particular threadPoolExecutor.
  -isTerminated() method can be used to check if particular thread pool executor is terminated or not.
  */
public class multithreading {
    
}
