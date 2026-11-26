// ------------------------------------------- Java Fundamentals --------------------------------------------------------------->
// Java : Java is a high-level, general-purpose, object-oriented programming language designed to be portable, secure, robust and suitable for building applications across different platforms.
//      : Java was developed by Sun Microsystems, and Oracle subsequently acquired Sun.

// Java is purely object oriented or not?
// Java is not purely object-oriented because it supports primitive data types that are not objects.

// ------------------------------------------- Features of Java --------------------------------------------------------------->
// Platform Independent : Java source code is compiled into bytecode rather than directly into machine code for a specific CPU and OS.
//                      : The bytecode is executed by a JVM compatible with that platform. And that bytecode can run on compatible JVMs across different operating systems. JVM is platform dependent

// Automatic memory management : Java developers don't generally manually free object memory like in C++.
//                             : When an object is no longer reachable from the program's live references, it may eventually become eligible for garbage collection.
//                             : Eligible does not mean immediately deleted.

// Multithreading : Java supports threads and higher-level concurrency utilities.
//                : In real applications, you may also use ExecutorService, CompletableFuture, locks, concurrent collections and other APIs.

// Strong typing : Java requires types to be declared or inferred in specific contexts and performs compile-time and runtime type checks.

// Other Features : Object Oriented : Supports classes, objects, inheritance, polymorphism, encapsulation and abstraction.
//                : Simple : Designed with a relatively streamlined language syntax compared to some older languages such as C++.
//                : Robust : Supports exception handling, type checking and runtime checks.
//                : Secure : Uses mechanisms such as bytecode verification, access control and runtime protections.
//                : Portable : Bytecode and standard APIs help programs behave consistently across platforms.
//                : High performance : JIT compilation can optimize frequently executed code into native machine instructions.
//                : Distributed-system friendly : Networking libraries and APIs support communication across systems.
//                : Dynamic linking : Classes can be loaded and linked at runtime as needed.

// ------------------------------------------- Java & C++ --------------------------------------------------------------->
// Java Execution Pipeline : "Write Once, Run Anywhere" (WORA)
//                         : Source Code (.java) : You write human-readable Java code and save it in a .java file.
//                         : Compilation to Bytecode (.class) : The Java compiler (javac) checks for syntax errors and translates the .java file into Bytecode (.class file).
//                                                            : Bytecode is a highly optimized, intermediate set of instructions that is platform-independent—it does not belong to any specific CPU or OS
//                         : Execution via the JVM : When you run the program (java ClassName), the Java Virtual Machine (JVM) takes over
//                                                 : Class Loader & Verifier : Loads the .class file into memory and checks the bytecode for security and structural validity.
//                                                 : Interpreter & JIT Compiler : The JVM's Execution Engine reads the bytecode. An Interpreter translates it line-by-line into native machine code
//                                                                              : Simultaneously, the Just-In-Time (JIT) compiler detects frequently executed code ("hotspots") and compiles them directly into native machine code at runtime to boost performance.
//                                                 : OS / Hardware : The underlying operating system and CPU execute these translated instructions

// C++ Execution Pipeline : C++ prioritizes direct hardware access and raw execution speed by tailoring the output specifically to the machine it will run on
//                        : Source Code (.cpp) : You write C++ code in .cpp (and header .h) files.
//                        : Preprocessing, Compilation & Linking (Native Executable) : A C++ compiler (like GCC, Clang, or MSVC) processes the code through several stages.
//                                                                                   : Stage 1 : Preprocessor - Expands macros and includes header files (#include).
//                                                                                   : Stage 2 : Compiler - Translates the code directly into assembly and then into object code (.o or .obj) tailored to your exact CPU architecture (e.g., x86, ARM).
//                                                                                   : Stage 3 : Combines your object code with external libraries and OS-specific bindings to produce a single Native Executable (e.g., .exe on Windows, or a binary on Linux/macOS)
//                        : Direct Execution on OS / Hardware : When you run the executable, the operating system loads it directly into RAM, and the CPU executes the machine instructions immediately without any middleman or virtual machine.

// ------------------------------------------- JDK, JVM & JRE --------------------------------------------------------------->
// JVM (Java Virtual Machine) : The JVM is the runtime engine responsible for executing Java bytecode.
//                            : Major Responsibilities : Loading classes, Verifying bytecode, Managing runtime execution, Memory management, Garbage collection & Executing bytecode using interpretation and JIT compilation.

// JRE (Java Runtime Environment) : The JRE refers to a runtime environment containing the JVM and the runtime libraries and supporting components needed to run Java applications.
//                                : In modern Java distributions, a separate packaged JRE isn't always provided. Custom runtime images can be built using tools such as jlink.

// JDK (Java Development Kit) : The JDK is the development kit used to develop, compile, debug and package Java applications.
//                            : It includes the Java runtime components and development tools.
//                            : Common Tools : javac, java, javadoc, jar, jshell, jdb, javap etc.

// Questions : Question 1 : Can a .class file be converted back into Java code?
//                        : Answer : In many cases, bytecode can be decompiled into Java-like source code using decompilers. However, the recovered code may not exactly match the original source code, comments, variable names or structure.
//           : Question 2 : Can we run a .java file without creating a .class file manually?
//                        : Answer : Yes. Starting with Java 11, Java supports single-file source-code execution. You don't have to explicitly run javac first.

// ------------------------------------------- Bytecode --------------------------------------------------------------->
// Bytecode is the intermediate instruction representation generated by the Java compiler, designed to be executed by a JVM.
// It is stored in .class files.

// Questions : Question 1 : Why does Java use bytecode?
//                        : Answer : Imagine Java directly compiled into Windows-specific machine code.
//                                 : That would mean you would need separate binaries for : Windows, Linux, macOS & Different hardware architectures.
//                                 : Instead, Java compiles into bytecode. The JVM on each platform handles execution.
//           : Question 2 : Is bytecode machine code?
//                        : Answer : No, Bytecode is designed for the JVM. Machine code is instruction code intended for a specific processor architecture.

// ------------------------------------------- Java Versions, LTS & Versioning --------------------------------------------------------------->
// Java evolves continuously. New versions introduce language features, library improvements, performance improvements, security updates and JVM enhancements.
// Example Java Version Improvements : Java 8 : Lambdas, Streams, functional interfaces, major modern Java adoption.
//                                   : Java 9 : Modules, JShell.
//                                   : Java 10 : Local variable type inference with var.
//                                   : Java 11 : LTS release, additional APIs and improvements, source-file launch mode.
//                                   : Java 12 : LTS, sealed classes, modern language features.
//                                   : Java 21 : LTS, virtual threads, record patterns, pattern matching for switch.
//                                   : Java 25 : LTS, modern Java release with further language, runtime and ecosystem evolution.

// LTS (Long Term Support) : An LTS release is a release for which vendors generally offer longer support periods, depending on the vendor's support policy.
//                         : Example : Java 17, 21 and 25 are LTS releases.
//                         : Companies often choose LTS versions because they provide : Longer support and maintenance options, Security updates, Stability for enterprise environments & More predictable upgrade cycles.

// ------------------------------------------- Main Method - Entry Point For Java App --------------------------------------------------------------->
// Main Code : "public class Main { public static void main(String[] args) { System.out.println("Hello World"); } }"

// Components : public : This is the access modifier
//                     : It allows the method to be accessible from other classes, subject to the surrounding access and module rules.
//                     : The conventional launcher entry point needs to be accessible appropriately.
//            : static : It means that the method belongs to the class rather than requiring an instance of the class.
//                     : The conventional Java launcher can invoke the entry point without first constructing an instance of Main.
//                     : For example, without static, you would normally need an object : Main obj = new Main(); Then obj.run();
//            : void : It means that the method does not return a value.
//            : main : This is the method name recognized as the conventional entry point by the Java launcher.
//            : String[] args : This is an array of strings that receives command-line arguments.
//                            : The second argument is also a string, not an integer.

// Questions : Question 1 : Can we change the name of args? 
//                        : Answer : Yes. args is simply a variable name.
//           : Question 2 : Can we write String args[]?
//                        : Answer : Yes. Both are valid Java syntax. However, String[] args is generally preferred because it follows conventional Java style.
//           : Question 3 : Can we write String... args?
//                        : Answer : Yes. Varargs syntax can be used for the conventional entry point.
//           : Question 4 : Can we overload main()?
//                        : Answer : Yes. The Java launcher recognizes the conventional entry-point form, not arbitrary overloaded main() methods.
//           : Question 5 : Can main() be non-static?
//                        : Answer : The conventional Java launcher entry point is traditionally static.
//                                 : While newer alternatives also allow to write small programs & scripts using void main() { IO.println("Hello, World!"); }

// ------------------------------------------- Java Packages --------------------------------------------------------------->
// A package in Java is a mechanism for grouping related classes, interfaces and other types into a namespace.
// Benefit : Packages help organize code and avoid naming conflicts.
// Questions : Question 1 : Why do we use packages?
//                        : Answer : Organization, Avoid naming conflicts, Access control, Maintainability
//           : Question 2 : What is a fully qualified class name?
//                        : Answer : The fully qualified name (FQN) is the complete name of a class, including its package. "com.example.student.Student". It uniquely identifies a class within its naming context.

// Imports : Imports allow us to refer to types using their simple names instead of writing their fully qualified names throughout the code.
//         : Without imports : "java.util.ArrayList<String> names = new java.util.ArrayList<>();" everytime you need it
//         : With imports : "import java.util.ArrayList;" once
// Questions : Question 1 : What does import actually do?
//                        : Answer : Importing a class does not mean that the class is instantiated, and it does not necessarily mean that the class is immediately loaded into the JVM.
//           : Question 2 : Types of imports
//                        : Single-type import : Imports a specific type. Example - "import java.util.ArrayList;"
//                        : Wildcard import : It does not import subpackages. Example - "import java.util.*;".
//                        : Static import : Static imports allow you to refer to accessible static members of a type without qualifying them with the type name. Example - "import static java.lang.Math.PI;"
//                        : Static wildcard import : This allows referencing accessible static members by their simple names. "import static java.lang.Math.*;"
//           : Question 3 : Is java.lang imported automatically?
//                        : Answer : Yes, the java.lang package is automatically available for common Java types. Some example : String, Object, System etc
//           : Question 4 : Does import java.util.* import subpackages?
//                        : Answer : No, you would need to import its types separately.
//           : Question 5 : Can we import two classes with the same name?
//                        : Answer : Suppose "java.util.Date" & "java.sql.Date". Here, you cannot normally import both types with the same simple name and use Date unambiguously. Instead, use one import and qualify the other
//                                 : Means, import java.util.Date; & in the code to use another Date you need to write explicitly "java.sql.Date sqlDate;"

// ------------------------------------------- Access Modifiers --------------------------------------------------------------->
// Java has four primary access levels.
// Modifiers : "private" : Only accessed in same class
//           : "default" / package-private : Only access inside the same class & package
//           : "protected" : Only access inside the same class, same package & sub-class in different package
//           : "public" : Anywhere

// Questions : Question 1 : Class accessibility vs member accessibility
//                        : Answer : Narrower access modifier uphelps accessibilty rules for a class & its members.
//                                 : Example : A private display method cannot be accessed from the outside even if the class is public

// --------------------------------------------------- Java Variables & Data Types -------------------------------------------------------------->
// Primitive Data Types : Primitive data types are the basic built-in types in Java that represent simple values such as numbers, characters and boolean values.
//                      : There are total 8 of these types
//                      : Types : byte : 8 bits (-128 to 127)
//                              : short : 16 bits (-32,768 to 32,767)
//                              : int : 32 bits (-2³¹ to 2³¹ - 1)
//                              : long : 64 bits (-2⁶³ to 2⁶³ - 1)
//                              : float : 32 bits (Approx. 6–7 decimal digits of precision)
//                              : double : 64 bits (Approx. 15–16 decimal digits of precision)
//                              : char : 16 bits (0 to 65,535 UTF-16 code units)
//                              : boolean : JVM-Dependent Representation (true or false)

// Questions : Question 1 : Why not use float or double for financial calculations?
//                        : Answers : Floating-point types represent numbers using binary floating-point formats. Many decimal fractions cannot be represented exactly.
//                                  : For money-related calculations, you generally use "BigDecimal" through "import java.math.BigDecimal;"
//                                  : Important : Construct BigDecimal from a decimal string or use BigDecimal.valueOf(double) when appropriate, rather than directly using new BigDecimal(double) for typical decimal monetary values.
//           : Question 2 : Can char store emojis?
//                        : Answer : No, a single Java char cannot store most emojis.
//                                 : Think of a char like a single small box that can only hold a certain amount of data (16 bits).
//                                 : Regular letters fit : Standard characters like 'A', '5', or '@' are small enough to fit neatly inside one char box.
//                                 : Emojis are too big: When Java was first created, there weren't nearly as many symbols as there are today. Now, with thousands of emojis (like 🚀 or 😂) and rare symbols, they take up double the space.
//                                 : Because an emoji is too big for one box, Java splits it across two char boxes side-by-side (called a surrogate pair). If you try to force an emoji into a single char, it gets cut in half and won't work—resulting in a compiler error or a broken ? symbol.
//                                 : Solution : Use String, a String is like a row of boxes taped together, so it easily holds emojis without breaking them : char emoji = '🚀' Compile Error. Hence, String emoji = "🚀" // Works
//                                            : Things to consider with emojis : Watch out for .length() - Because "🚀" uses two char boxes under the hood, "🚀".length() actually returns 2, not 1!
//                                                                             : Use Code-Point APIs : When counting or looping through text that might have emojis, use s.codePointCount(0, s.length()) instead of .length(). A "code point" represents the whole character, no matter how many boxes it takes up.

// Reference Data Types : Reference types are types whose variables hold references to objects or can hold the null reference.
//                      : Unlike primitive variables, reference variables are not directly storing the object itself in the ordinary conceptual model. They refer to objects.
//                      : Examples : Classes, Arrays, Interfaces, Enums, Records, String etc
//                      : Creates the references to the objects created on heap

// Questions : Question 1 : What is "null"?
//                        : Answer : null represents the absence of an object reference.
//                                 : Example : Student student = null; Means, The variable doesn't currently refer to a Student object.
//                                           : If not handled correctly then will return in NullPointerException

// Primitive vs Reference Types
// Differences : Types : 8 Built In | Classes, Arrays, Interfaces etc
//             : Value : Primitive value | Holds references/null
//             : Null Handling : No | Yes
//             : Methods : No Instance methods directly | Can access members through a reference when accessible
//             : Assignment : Copies the primitive value | Copies the reference value
//             : Default values for fields : Primitive-specific defaults | null
//             : Wrapper types : Not wrapper types | Integer, Double, etc.

// Questions : Question 1 : Is Java pass-by-reference?
//                        : Answer : No. Java is strictly pass-by-value. For primitive arguments, the primitive value is copied. For reference arguments, the reference value is copied. That means a copy of the reference is passed, not the original reference variable.
//                                 : Although the copy of reference also contains the same address to the object on heap, so it may look like pass by reference but its not

// --------------------------------------------------- Type Casting -------------------------------------------------------------->
// Type casting is the process of converting a value from one type to another, where the conversion is permitted by Java.
// Need : Because Java is strongly typed and certain operations or assignments require compatible types.

// Types of Conversion : Implicit conversion : Conversion happens without an explicit cast where the language permits it.
//                     : Explicit conversion : The programmer explicitly requests a conversion using casting syntax.
//                     : Widening conversion : Conversion to a type that generally represents a broader range or precision.
//                     : Narrowing conversion : Conversion to a type with a smaller range or precision, which may lose information.

// Explore more rules for better understanding

// --------------------------------------------------- Wrapper Classes -------------------------------------------------------------->
// Wrapper classes are object types that represent the corresponding primitive values.
// Java has 8 primitive types and corresponding wrapper classes.

// Examples : byte - Byte
//          : short -  Short
//          : int - Integer
//          : long - Long
//          : float - Float
//          : double - Double
//          : char - Character
//          : boolean - Boolean

// Questions : Question 1 : Why do wrapper classes exists?
//                        : Answer : Primitive types aren't objects, but many Java APIs and data structures operate on objects.
//                                 : For example, Java Collections cannot use primitive types as their type arguments.
//                                 : We cannot write : List<int> numbers = new ArrayList<>(); - The collection stores Integer objects or null references, rather than primitive int values directly.

// Important Methods in Wrapper Classes
// Methods : Conversion : ".parseInt(value) and similar variations" : Converts a string to a primitive data type
//                      : ".valueOf(value) for every wrapper class" : Creates or obtains an Wrapper object representing the parsed value. Depending upon wrapper class used to call it out
//         : Comparison : ".equals()" : Wrapper classes have overriden the Object class's .equals() method. So don't rely on "==" for reference types as it compares only references & not values

// Important Case Study : Java's Integer Cache (-128 to 127)
// When you assign a number to an Integer variable, Java automatically uses Integer.valueOf(). To save memory and boost performance, Java pre-creates and reuses Integer objects for numbers between -128 and 127.
// Then : 20 == 20 is true, since 20 is inside the cached range, both variables point to the exact same object in memory. == compares memory addresses, sees they match, and returns true.
//      : 200 == 200 is false, since 200 is outside the cached range, Java creates two separate objects on the heap. == sees two different memory addresses and returns false.
// That's why : Never use == to compare wrapper objects (Integer, Long, etc.), it checks memory addresses, which leads to unpredictable results due to caching.
//            : Always use .equals() (or Objects.equals(a, b) to avoid NullPointerException) to safely compare their actual values.

// --------------------------------------------------- Autoboxing & Unboxing -------------------------------------------------------------->
// These concepts are directly related to wrapper classes.
// Autoboxing : Autoboxing is the automatic conversion of a primitive value into its corresponding wrapper type.
//            : Example : int number = 10; & Integer value = number; - Autoboxing (Conceptually Integer value = Integer.valueOf(number);)
//                      : Java automatically converts the primitive int into an Integer.
// Unboxing : Unboxing is the automatic conversion of a wrapper object into its corresponding primitive value.
//          : Example : Integer value = 10; & int number = value; - Unboxing (Conceptually int number = value.intValue();)

// Questions : Question 1 : Null unboxing - Integer number = null; int value = number; Valid?
//                        : Answer : This throws "NullPointerException" - Because Java attempts to unbox a null reference into a primitive value.

// --------------------------------------------------- "var" & Its Limitations -------------------------------------------------------------->
// Java var vs. JavaScript var (Huge Difference!)
// JavaScript var (Dynamic & Loose) : A variable has no fixed type. You can do var x = 10; and on the next line do x = "Hello"; without error. Also, JS var leaks out of if/for blocks (function-scoped), which is why JS developers avoid it and use let/const instead.
// Java var (Static & Strict) : Java is still strictly typed! When you write var name = "Utkarsh";, the Java compiler looks at "Utkarsh", locks name's type permanently to String, and writes String name = "Utkarsh"; into the bytecode. You cannot reassign name = 123; later—it will fail to compile.

// Purpose : Before Java 10, Java was famous for repetitive, noisy boilerplate code especially with complex Generics and Streams.
//         : Example 1 : Map<String, List<Map.Entry<Integer, UserAccount>>> userAccountsByRegion = new HashMap<>();
//                     : var userAccountsByRegion = new HashMap<String, List<Map.Entry<Integer, UserAccount>>>();
//                     : The purpose of var is to reduce visual clutter when the type is already obvious from the right-hand side, making code cleaner and easier to read.
//         : Example 2 : Without var : String name = "Utkarsh"; int age = 24; ArrayList<String> names = new ArrayList<>();
//                     : With var : var name = "Utkarsh"; var age = 24; var names = new ArrayList<String>();

// --------------------------------------------------- Local, Instance & Static variables -------------------------------------------------------------->
// Local Variables : A local variable is a variable declared inside a method, constructor, block or loop.
//                 : It is used to store temporary data that is required while a particular piece of code is executing.
//                 : Where can local variables be declared : Inside methods
//                                                         : Inside constructors
//                                                         : Inside {} blocks
//                                                         : Inside loops
//                                                         : Inside conditional statements
//                 : Important Characteristics : Default Values : No default value
//                                             : Lifetime : Generally exists while that block/method executes
//                                             : Access Modifier : Cannot use public, private, protected or static for ordinary local variables

// Instance Variable : An instance variable is a variable declared inside a class but outside methods, constructors and blocks, without the static keyword.
//                   : Instance variables belong to an individual object.
//                   : Each object gets its own copy of instance variables.
//                   : Important Characteristics : Declaration : Inside class, outside methods
//                                               : "static" Keyword : Not applicable
//                                               : Default value : Yes
//                                               : Initialization : Automatically gets a default value, or you can assign one
//                                               : Access : Through an object, or directly within instance context
//                                               : Lifetime : As long as the object remains reachable, subject to garbage collection
//                   : Default values : byte, short & int : 0
//                                    : long : 0L
//                                    : float : 0.0f
//                                    : double : 0.0d
//                                    : char : '\u0000'
//                                    : boolean : false
//                                    : Any reference type : null

// Static Variables : A static variable is a variable declared inside a class using the static keyword. It belongs to the class rather than individual objects.
//                  : Instead of every object having its own copy, the class generally shares one static variable.
//                  : Usecase : Store shared information across objects. Maintain counters. Define constants. Store class-level configuration or shared state.
//                  : Default values : Same as instance variables

// Definite Assignment Rule : It is a strict compile-time rule in Java that guarantees every local variable and blank final variable is guaranteed to have a value assigned to it before it is read or used.
//                          : If the compiler cannot prove with 100% certainty that a variable has been initialized across every possible execution path, it refuses to compile your code (variable might not have been initialized).

// --------------------------------------------------- Constants & Final Variables variables -------------------------------------------------------------->
// Constants : A constant is a value that is intended not to change after it has been assigned.
//           : In Java, constants are generally implemented using the final keyword.
//           : Follow Naming Conventions : Constants are generally written in uppercase letters with underscores.

// Final Variables : This is slightly different from the concept of constants.
//                 : final is a keyword that restricts reassignment of a variable after it has been assigned.
//                 : It can be applied to local variables, instance variables and static variables.
//                 : Final reference variable (Interesting Case) : A final reference cannot be reassigned to another object, but the object it refers to may still be mutable.
//                                                               : Example : final StringBuilder sb = new StringBuilder("Hello");
//                                                                         : sb.append(" World"); // Allowed
//                                                                         : sb = new StringBuilder("Java"); // Compilation error

// Constants Vs Final Variables : Constant is simply a specific type of final variable. All constants are final variables, but not all final variables are constants.
//                              : "final" Variable (Assigned Once) : A final variable means its value or reference cannot be reassigned once it has been initialized.
//                                                                 : However, each object or method call can have a different value, and it can be decided at runtime.
//                                                                 : Examples : "final String userId;" & initialising it during the runtime
//                              : Constants : (static final + Compile-Time Value) : A true Constant in Java is a value that is fixed for the entire program, never changes across any object, and is known at compile time. By convention, constants are written in UPPER_SNAKE_CASE.
//                                                                                : To make a true constant in Java, you combine static + final (and usually public or private)
//                                                                                : Example : "public static final double PI = 3.14159;" - value defined at the compile time
//                                          : (static final + Run-Time Value) : If a static final variable holds an object or gets its value from a method call at runtime, developers still name it in UPPER_SNAKE_CASE and treat it as a constant—even though the JVM initializes it when the class loads rather than at compile time
//                                                                            : Example : "public static final LocalDate TODAY = LocalDate.now();"