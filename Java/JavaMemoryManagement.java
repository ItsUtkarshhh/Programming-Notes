// -------------------------------------------------- JDK, JRE & JVM Working & Internals ------------------------------------------------------------------>
// The High-Level Relationship: JDK vs. JRE vs. JVM
// Think of them as a set of Russian nesting dolls : JVM (Java Virtual Machine): The engine. It executes Java bytecode and translates it into machine-specific instructions for your CPU. It is platform-dependent (Windows, Linux, and macOS each have their own specific JVM implementation). Contains Class Loaders, Interpreter, Compiler & Runtime Data Areas 
//                                                 : JRE (Java Runtime Environment): The car. It bundles the JVM together with standard class libraries (java.lang, java.util, etc.) and supporting files needed to run compiled applications.
//                                                 : JDK (Java Development Kit): The full workshop/toolbox. It bundles the JRE along with developer tools like the compiler (javac), debugger (jdb), and archiver (jar) to write and build code.   

// JVM Internal Architecture    
// When interviewers ask about JVM internals, they expect you to break down its architecture into three core subsystems:
// 1. Class Loader Subsystem
// 2. Runtime Data Areas (Memory Management)
// 3. Execution Engine

// Class Loaded Subsystems -------------------------------------------->
// Sub Parts : Loading : Bootstrap Loader (CEO) | Platform Loader (Manager) | Application Loader (Clerk)
//           : Linking : Verification (Structural check) | Preparation (Memory allocation for static) | Resolution (Symbolic -> Direct links)
//           : Initialization : Executes static blocks | Assigns static variable values

// Loading : Think of the Java Virtual Machine (JVM) as a secured corporate office, and Class Loaders as the office assistants responsible for fetching files (your .class files) whenever a manager (the JVM) needs to execute a task
//         : The JVM doesn't load all your code into memory at once when a program starts. It loads classes dynamically on demand, only when they are first called. To do this without crashing, loading duplicates, or letting hackers inject malicious code, Java uses a strict hierarchy of built-in assistant loaders
//         : The Strict Chain of Command : Bootstrap Class Loader (The CEO) : The root loader. It is built directly into the JVM (written in C/C++). Its sole job is to load core, trusted Java files (like java.lang.Object or java.lang.String)
//                                       : Platform / Extension Class Loader (The Manager) : The child of the Bootstrap loader. It loads platform extension features and modules
//                                       : Application / System Class Loader (The Clerk) : The child of the Platform loader. This is the loader that actually looks at your code—the files you wrote and the external library JARs you added to your project's classpath
//         : Principle 1 (The Delegation Model (Passing the Buck)) : Means "Always check with the boss before you do any work yourself."
//                                                                 : How It Works : When the JVM suddenly encounters a class in your code (e.g., UserService), it tells the Application Class Loader to fetch it. Instead of searching your folders, the Application loader immediately hands the request up to its parent, the Platform Class Loader. The Platform loader does the same thing and hands it up to the Bootstrap Class Loader.
//                                                                                : The Bootstrap loader looks in the core Java files. If it finds it, it loads it. If not, it passes the request back down to the Platform loader & then further if found then its fine, otherwise forwards down to Application Class Loader.
//                                                                                : If still not found, then throws - "ClassNotFoundException"
//                                                                 : Why It Matters : Imagine a hacker writes a malicious class named java.lang.String designed to steal passwords, and includes it in your project's folders. When your code calls String, the Application loader asks the parent, which asks the Bootstrap loader. The Bootstrap loader says, "Oh, I have the official java.lang.String right here in the core Java libraries!" and loads the safe version. The hacker's malicious file is ignored entirely, keeping the application safe.
//         : Principle 2 (The Visibility Principle (One-Way Mirrors)) : The Visibility Principle dictates that visibility only goes upwards, never downwards. A child loader can see what its parent has loaded, but a parent loader has absolutely no idea what its children have loaded.
//         : Principle 3 (The Uniqueness Principle (No Duplicates)) : The Uniqueness Principle ensures that a single class file is loaded exactly once within a given loader chain.
//                                                                  : Let's say your program uses java.util.HashMap in 50 different files. The very first time it is called, the request travels up to the Bootstrap Loader, which reads the file and loads it into the JVM's memory.
//                                                                  : The next 49 times your program uses a HashMap, the JVM doesn't waste time refetching or rebuilding it. Because of the Delegation Model, the loader checks the hierarchy first. The parent instantly says, "I already loaded that earlier, here is the existing class blueprint." This prevents the JVM from clogging up memory with duplicate blueprints of the exact same class.
//         : Some Misconception : Are these class loaders are classes? : Are they classes? Yes, the Platform and Application loaders are written in Java (BuiltinClassLoader subclasses). The Bootstrap loader is the only exception—it is native C/C++ code baked into the JVM core.
//                              : Do they follow Inheritance? : No. This is a massive interview trap. They do not use object-oriented inheritance (e.g., Application does not extend Platform). Instead, they use Composition (Delegation).
//                              : When you create an instance of the Application Loader, it holds a reference to the Platform Loader in a variable called parent. It is a logical parent-child chain, not class inheritance.
//                              : The JVM does not load, link, and initialize all classes in your project when the program starts. It does it dynamically. If your code calls UserService on line 10, the JVM runs UserService through the entire Loading -> Linking -> Initialization pipeline right then and there. If your code never hits line 50 which calls PaymentService, then PaymentService is never loaded, linked, or initialized at all.

// Linking : In the Loading phase, the loader simply grabs the raw binary data of the .class file and brings it into the JVM. At this point, it is just a raw stream of bytes sitting in memory. The JVM doesn't trust it yet, doesn't know how much memory it needs, and doesn't know how it connects to other classes.
//         : Linking is the intermediate factory phase that transforms this raw byte data into a secure, structured, and fully wired component ready for execution.
//         : It happens in three strict, sequential steps : Verification, Preparation, and Resolution.
//         : Steps : Verification (The Security Guard & Quality Check) : This is the most critical step for JVM security. Java ensures that the binary data of the class file adheres strictly to the specifications of the Java Virtual Machine. It prevents poorly compiled or maliciously altered code from crashing the system.
//                                                                     : It Checks : The Magic Number : Every valid Java class file must begin with the 4-byte hexadecimal magic number 0xCAFEBABE. If you open a .class file in a text editor and change even one character, the verifier reads the first 4 bytes, realizes it isn't 0xCAFEBABE, and rejects it immediately.
//                                                                                 : Structural Correctness : It ensures that loops have proper exit points, methods match their declarations, and variables are always initialized before they are read.
//                                                                                 : Stack Map & Type Safety : It checks that code doesn't attempt illegal type casting (e.g., trying to treat an int as an object reference or accessing memory directly like in C++).
//                                                                     : If Verification fails : The JVM throws a java.lang.VerifyError and halts
//                 : Preparation (The Memory Allocator) : Once the JVM knows the class file is safe, it looks at the static fields (class-level variables) defined inside that class. During Preparation, the JVM allocates memory space in the Method Area for these static variables and assigns them their default values based on their data type, not the values you wrote in the code.
//                 : Resolution (The Linker / Wireman) : When a class is compiled, it doesn't contain hardcoded memory addresses pointing to other classes or methods. Instead, it contains Symbolic References (basically text strings that state the name of the class, method, or variable it wants to interact with).
//                                                     : Resolution is the process where the JVM navigates the Runtime Constant Pool and replaces these logical symbolic text names with Direct References (actual, physical memory pointers).
//                                                     : Once Linking wraps up, the JVM moves to the final phase of the Subsystem - Initialization, where those static variables (0, false, null) finally get their real values (5000, true, "Google").

// Initialization : During this phase, the JVM executes all static initializers. This includes two things : 1. The explicit assignment of values to your static variables. 
//                                                                                                        : 2. The execution of any code inside static { ... } blocks.
//                : Under the hood, the Java compiler automatically collects all static variable assignments and static initialization blocks from your code and merges them into a single, hidden system method called <clinit> (short for Class Initialization). During this phase, the JVM simply executes this hidden <clinit> method exactly once.
//                : The Strict Rules of Initialization : Rule 1 : It Only Triggers on "Active Use" - A class will never be initialized unless your application actively interacts with it for the first time.
//                                                     : Rule 2 : Parents Initialize First - If a child class triggers initialization, the JVM stops and checks if its parent class has been initialized yet. If not, the parent class initializes first.
//                                                     : Rule 3 : It is Thread-Safe and Runs Exactly Once. If 50 threads simultaneously attempt to access a class for the very first time, the JVM uses internal locks to ensure that only one thread executes the <clinit> initialization phase. The other 49 threads wait patiently until initialization wraps up, and then they safely share the initialized class structure.

// Runtime Data Areas (Memory Management) -------------------------------------------->
// Once the Class Loader Subsystem finishes loading, linking, and initializing a class, it needs a place to store those blueprints, variables, and code instructions. The JVM allocates a large block of memory from your computer's RAM and divides it into five distinct zones.
// The Architecture Breakdown : The JVM divides these five areas into two categories : Shared Areas - Accessible by all threads in your application
//                                                                                   : Thread-Private Areas - Allocated fresh for every single individual thread and destroyed when that thread stops

// Shared Memory Areas (The Common Areas) : These areas are created when the JVM starts up and are destroyed only when the application completely shuts down. Every thread running in your program shares this space.
//                                        : Method Area : The Method Area is a global repository that stores all the class-level blueprints. When a class passes through the Class Loader Subsystem, its structure is permanently written here.
//                                                      : What it stores : Class structural metadata (field names, method names, modifiers), the Runtime Constant Pool (literal strings, method references), and all static variables (like the maxConnections = 100 we initialized earlier).
//                                        : Heap Area : The Heap Area is the largest memory zone in the JVM. It is the central storage location where all objects and arrays live. Every time you write the keyword new in Java, memory is instantly carved out of the Heap.
//                                                    : What it stores : Actual instances of classes (UserService user = new UserService()). Even if an object is created inside a short method, the object itself sits in the Heap. The Garbage Collector (GC) constantly patrols this area to clear out objects that are no longer being used.

// Thread-Private Memory Areas (The Personal Workspace) : Every time a new thread is spawned (like a background worker or a new user request hitting a server), the JVM builds a brand-new set of these three areas exclusively for that thread. No other thread can look inside or access them.
//                                                      : JVM Stack : The JVM Stack controls method execution. It tracks exactly which methods are currently running and stores temporary data. Every single time a thread calls a method, a new Stack Frame (a temporary memory block) is pushed onto the top of the stack. When the method completes, its frame is popped off and destroyed.
//                                                                  : What It Stores : Local variables (variables declared inside methods, like int primitiveCount = 5) and references pointing to objects sitting in the Heap.
//                                                      : Program Counter Register : A thread can only execute one machine instruction at a time. The PC Register is a tiny memory slot that stores the memory address of the current JVM bytecode instruction being executed by that thread.
//                                                                                 : What It Stores : If the CPU decides to pause Thread A to let Thread B do some work (Context Switching), the PC Register acts as a bookmark. When the CPU returns to Thread A, it reads the PC Register to know exactly which line of bytecode to execute next.
//                                                      : Native Method Stack : Java code is compiled into bytecode, but sometimes Java needs to interact with low-level operating system code written in C, C++, or Assembly (using Java Native Interface or JNI). The Native Method Stack functions exactly like the standard JVM Stack, but it is reserved exclusively for tracking these low-level native OS methods.

// Execution Engine -------------------------------------------->
// Once the Class Loader Subsystem has successfully loaded your classes, and the Runtime Data Areas have mapped out space in the RAM, your application is ready to run. However, there is a fundamental problem - Your computer's CPU does not understand Java bytecode. CPUs only understand native machine code (binary 0s and 1s specific to your operating system, like Windows x64 or Mac Apple Silicon).
// The Execution Engine is the engine room of the JVM. Its sole job is to take the compiled bytecode sitting in the memory areas, read it instruction by instruction, execute it, and translate it into native machine code that your computer's CPU can run at lightning speed.

// The Three Core Components : Interpreter : The Interpreter reads the bytecode line by line and executes it on the fly.
//                                         : How It Works : Think of the Interpreter like a live human translator at a global conference. As soon as a bytecode instruction arrives, it instantly translates it to machine code and hands it to the CPU.
//                                         : Pros & Cons : It starts up instantly because it doesn't need to preprocess anything. However, if a specific loop runs 10,000 times, the interpreter will waste time translating the exact same lines of code 10,000 times. This makes it slow for heavy repetitive processing.
//                           : The JIT Compiler : To fix the interpreter's speed bottleneck, Java introduces the JIT Compiler.
//                                              : How it works : While the Interpreter is running the code, a sub-component called the Profiler monitors the application looking for "Hot Spots" (blocks of code, loops, or methods that are executed frequently).
//                                              : The Optimization : Once a method crosses a certain execution threshold, the JIT compiler steps in. It takes that entire "hot" method, compiles it all at once into optimized native machine code, and saves it directly in a special memory area called the Code Cache. The next time that method is called, the JVM completely bypasses the interpreter and runs the high-speed native code directly.
//                           : The Garbage Collector : Though it's a massive topic on its own, the Garbage Collector (GC) is officially a part of the Execution Engine. It constantly runs in the background to track objects sitting inside the Heap Area. When it detects that an object no longer has any active references pointing to it from the JVM Stack, it deletes the object and frees up that RAM for future allocations.

// Final End to End Flow of JVM -------------------------------------------->
// You have now completely mapped the entire internal universe of Java. Here is exactly what happens when you hit "Run" on a program
// The Class Loader Subsystem : Grabs your .class file, verifies its safety structure (0xCAFEBABE), allocates space for static variables, and resolves symbolic links.
// The Runtime Data Areas : Organizes the computer's RAM. The Method Area holds the class blueprints, the Heap holds your objects, and the JVM Stack opens up individual execution channels for your running threads.
// The Execution Engine : The Interpreter jumps into action executing code instantly line-by-line, the JIT Compiler accelerates your heavy loops into native computer code, and the Garbage Collector keeps the memory clean.

// ----------------------------------------------- Garbage Collection & Lifecycle ------------------------------------------------------------>
// Purpose : Garbage Collection (GC) is the JVM's automatic memory management process that frees developers from manual memory deallocation (free() or delete in C/C++).

// The 7-Stage Object Lifecycle : An object transitions through specific lifecycle states from allocation to memory release
//                              : Created : Memory is allocated on the Heap, constructors run, and field initializations execute
//                              : In Use (Strongly Reachable) : Held by at least one live reference in a running thread's stack frame or a static context
//                              : Invisible : Out of scope for current execution block, but the reference frame might briefly remain active in execution (e.g., intermediate compiler optimizations)
//                              : Unreachable : No active references point to the object, it is now eligible for Garbage Collection
//                              : Collected : The JVM's GC algorithm marks the object and identifies it for destruction
//                              : Finalized : If the object overrides cleanup methods, JVM queues it for finalization before memory release
//                              : Deallocated : Physical memory on the Heap is reclaimed.

// When Does an Object Become Eligible for GC? An object is eligible for GC when it is unreachable from any GC Root.
// GC Roots include : Local variables living in active thread stack frames
//                  : Static variables in loaded class definitions
//                  : Active Java thread objects
//                  : JNI (Java Native Interface) global/local references

// Generational Garbage Collection : Generational Garbage Collection is built on an empirical observation called the Weak Generational Hypothesis - most objects created in an application become unreachable (die) very quickly after their creation (e.g., local method variables, temporary loop objects, HTTP request/response payloads).
//                                 : Rather than scanning the entire Heap every time memory needs reclaiming (which would cause massive execution pauses), the JVM divides Heap memory into distinct regions based on the age of objects.
//                                 : Breakdown : Young Generations : The Young Generation is where fresh allocations occur. It is optimized for high-throughput, low-latency collection because 90%+ of these objects will not survive their first GC cycle. It is split into three parts
//                                                                 : Eden Spaces : The entry point. Every time you write new MyObject(), the memory is allocated inside Eden
//                                                                 : Survivor Spaces (S0 & S1 / From & To) : Two equally-sized spaces (Survivor 0 and Survivor 1). At any given moment, one survivor space is active (holding objects) while the other is completely empty. 
//                                             : Old Generation : Contains objects that have survived multiple rounds of Garbage Collection in the Young Generation. These are long-lived components like Spring Beans, Singletons, DB Connection Pools, and global application state caches.

// End-to-End Lifecycle : Allocation in Eden : When your application executes new Order(), memory is allocated in the Eden Space.
//                      : Triggering Minor GC : When Eden becomes completely full, the JVM triggers a Minor GC. Application execution experiences a brief "Stop-The-World" (STW) pause while the collector scans only the Young Generation
//                      : Copying to Survivor Space : Unreachable objects in Eden are reclaimed immediately
//                                                  : Live (reachable) objects are copied to the empty Survivor Space (e.g., S0)
//                                                  : Their internal Age Counter (Tenuring Threshold) is set to 1
//                                                  : Eden is completely cleared
//                      : Ping-Ponging Between S0 and S1 : On the next Minor GC : Surviving objects from Eden AND S0 are copied over to S1
//                                                                              : The age counter for surviving objects increments by 1
//                                                                              : Eden and S0 are wiped clean
//                                                                              : Roles swap : S1 is now the active "From" space, and S0 becomes the empty "To" target for the next cycle
//                      : Tenuring (Promotion) to Old Generation : When an object survives enough Minor GC cycles to reach the MaxTenuringThreshold (JVM default is typically 15, configured via -XX:MaxTenuringThreshold), it is promoted to the Old Generation
//                      : Triggering Major / Full GC : When the Old Generation fills up, the JVM executes a Major GC (or Full GC). This scans the Old Generation (and optionally Metaspace) to clear dead long-lived objects

// ----------------------------------------------- Final Java Memory Architecture : The 4 Core Memory Spaces ------------------------------------------------------------>
// When a Java app runs, the JVM carves RAM into four distinct spaces
// 4 Core Areas : Method Area (Implemented as Metaspace) : What It Stores : Class blueprints, method bytecodes, static variables, and constant pools.
//                                                       : Where It Lives : Off-heap (Native OS RAM, outside the Garbage-Collected heap).
//                                                       : Why It Matters : In Java 8+, Metaspace replaced old PermGen and auto-resizes to prevent memory crashes.
//              : Heap Area (The Shared Playground) : What it stores : All object instances (new) and arrays.
//                                                  : Who accesses it : Shared by all threads.
//                                                  : Managed by : The Garbage Collector (GC).
//                                                  : Sub-divided into Generations (Weak Generational Hypothesis) : Young Generation : Where objects are born.
//                                                                                                                                   : Eden Space : New objects land here.
//                                                                                                                                   : Survivor Spaces (S0 & S1) : Objects ping-pong here during Minor GC as they age.
//                                                                                                                : Old Generation (Tenured) : Long-lived objects (e.g., singletons, Spring beans) that survive multiple minor GCs. Cleaned via Major/Full GC.
//              : Thread-Private Memory Areas (Personal Workspaces) : What It Stores : Workspace dedicated exclusively to each individual active thread.
//                                                                  : Contains three zones : JVM Stack : Stores method call frames, local variables, and object reference pointers.
//                                                                                         : PC Register : A tiny bookmark tracking the current line of bytecode being executed.
//                                                                                         : Native Method Stack : Tracks low-level C/C++ (JNI) method calls.
//              : Code Cache (Off-Heap) : What It Stores : Raw, high-speed native machine code compiled by the JIT Compiler from "hot" methods.
//                                      : Why It Is Separate : Lives outside the heap and metaspace so the CPU can execute compiled assembly instructions instantly.

// ----------------------------------------------------------------------------------------------------------->