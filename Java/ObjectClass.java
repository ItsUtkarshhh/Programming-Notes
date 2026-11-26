// ------------------------------------------------- Object Classes ------------------------------------------------------------------>
// Every single class in Java, whether you write class User {}, use String, or create an array int[] implicitly inherits (extends) from "java.lang.Object"

// How Object Lives In Memory : Divided into three area section inside the Heap
//                            : Object Header : Mark Word : Stores runtime state directly inside the object specifically its identity hash code, GC age counter (for Young to Old promotion), and thread lock state.
//                                            : Klass Pointer : A memory pointer referencing the class blueprint stored in Metaspace (so the JVM knows whether this object is a User, String, etc.).
//                            : Instance Data : Your actual fields (int id, String name).
//                            : Alignment Padding : HotSpot aligns all objects to 8-byte boundaries for CPU memory-fetch efficiency.
//                                                : Even an empty new Object() takes 16 bytes on a 64-bit JVM: 8 bytes Mark Word + 4 bytes compressed Klass Pointer + 4 bytes padding).

// ------------------------------------------------- Methods in Object Class ------------------------------------------------------------------>
// Complete Breakdown of Object Methods
// Category A (Comparison & Representation) ------------------------------------------->
// "toString()" : Purpose : Returns a string representation of the object
//              : Default Behaviour : Returns ClassName@HexadecimalHashCode (e.g., Student@74a14482)
//              : Best Practices : You should almost always override toString() in your custom classes to return meaningful field values (e.g., Student{name='Alice', id=101})
//              : Key Details : Return Type? String. Can be Overriden? Yes.
// "equals(Object obj)" : Purpose : Compares two objects for equality
//                      : Default Behaviour : Performs reference comparison (checks if both references point to the exact same object in memory, identical to ==).
//                      : Contract With hashCode() : If two objects are equal according to equals(), they must produce the same integer result from hashCode()
//                      : Key Details : Return Type? boolean. Can be Overriden? Yes.
// "hashCode()" : Purpose : Returns a unique integer hash code value for the object, heavily used in hash-based data structures like HashMap, HashSet, and Hashtable.
//              : Contract : If two objects are equal via equals(), their hash codes must match.
//                         : If two objects are unequal, their hash codes do not have to be different (though making them unique improves performance).
//              : Key Details : Return Type? int. Can be Overriden? Yes.
// "getClass()" : Purpose : Returns the runtime class of the object (java.lang.Class).
//              : Key Features : It is final, meaning you cannot override it. It is commonly used in reflection and type-checking comparisons (e.g., obj.getClass() == MyClass.class).
//              : Key Details : Return Type? Class<?>. Can be Overriden? No (final).

// Category B (Object Cloning) ------------------------------------------->
// "clone()" : Purpose : Creates and returns a exact shallow copy (clone) of the object
//           : Key Details : The class must implement the marker interface java.lang.Cloneable, otherwise throwing a CloneNotSupportedException.
//                         : By default, Object.clone() performs a shallow copy. You often need to override it to implement a deep copy.
//           : Key Details : Return Type? Object. Can be Overriden? Yes.

// Category C (Multithreading & Synchronization) ------------------------------------------->
// These methods coordinate thread communication and are tied to Java's monitor locks. They must only be called from within a synchronized block or method.
// "wait()" (Overloaded methods also) : Purpose : Causes the current thread to pause execution and release the object's monitor lock until another thread calls notify() or notifyAll() on the same object.
//                                    : Key Details : Return Type? void. Can be Overriden? No (final).
// "notify()" : Purpose : Wakes up a single random thread that is waiting on this object's monitor.
//            : Key Details : Return Type? void. Can be Overriden? No (final).
// "notifyAll()" : Purpose : Wakes up all threads waiting on this object's monitor.
//               : Key Details : Return Type? void. Can be Overriden? No (final).

// Category D (Memory Management) ------------------------------------------->
// "finalize()" : Purpose : Called by the Garbage Collector before reclaiming the object's memory, giving it a final chance to clean up external resources (like file streams or database connections).
//              : Key Details : Deprecated since Java 9, as it was unpredictable, caused performance bottlenecks, and introduced security risks
//                            : Modern Java uses try-with-resources or java.lang.ref.Cleaner instead
//                            : Return Type? void. Can be Overriden? Yes (Deprecated).

// ----------------------------------------------------------------------------------------------------------------------------------------->