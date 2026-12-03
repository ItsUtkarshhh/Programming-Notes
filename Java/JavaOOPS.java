// ------------------------------------------------- Classes and Objects ------------------------------------------------------------->
// Class : Blueprint or template that defines the properties (data) and behaviours (methods) that objects of that class can have.
//       : Consists : Fields, Methods, Constructors & Other Members

// Object : An object is an instance of a class. It represents a runtime entity with state, behaviour and identity.
//        : An object typically has three conceptual characteristics : State, Behaviour & Identity
//        : Object Creation in Java : Using the "new" keyword
//                                  : There are multiple ways : "new" keyword, reflection, cloning, deserialization	& factory method
//        : Multiple reference variables can refer to the same object, and a single object may be accessed through multiple references.
//        : Is an object the same as a reference variable? An object is the actual instance in memory holding data and behavior, while a reference variable stores a reference (or address) used to access that object.

// Object Creation : The most common way is using the new keyword.
//                 : Involes following steps : Memory is allocated for the object.
//                                           : Instance fields are initialized to their default values.
//                                           : Instance initialization code and constructors execute in the appropriate order.
//                                           : A reference to the created object is returned.

// ------------------------------------------------- Constructors ------------------------------------------------------------->
// A constructor is a special member of a class that is used to initialize a newly created object.
// Characteristics : Name must match the class name.
//                 : Have no return type, not even void. Cannot return any value (Some languages can show some exceptions like Py, Js & factory methods)
//                 : Invoked as part of object creation, except when explicitly invoking another constructor
//                 : Can be overloaded
//                 : Are not inherited
//                 : Cannot be overridden
//                 : Can have access modifiers
//                 : Can invoke another constructor using this() or super(), subject to Java's constructor invocation rules.

// Types : Default Constructor : There is a crucial distinction between a compiler-provided default constructor and a manually written no-argument constructor.
//                             : Compiler-provided default constructor : If you don't declare any constructor in your class, Java provides a default constructor.
//                                                                     : Conceptually : Constructor_Name { super(); }
//                             : Manually written no-arg constructor : Written by developer, Can exist alongside other constructors, Can contain custom logic & Can assign custom values
//                             : Questions : Questions 1 : Does Java always provide a default constructor?
//                                                       : Answer : No, Java provides a default constructor only when the class declares no constructor. If you create any constructor (default, parameterized, copy) then java will stop generating its default constructor
//       : Parameterized Constructor : A parameterized constructor accepts arguments to initialize an object's fields.

// Constructor Overloading : Constructor overloading means defining multiple constructors in the same class with different parameter lists.
//                         : Difference in, Number of parameters, Parameter types & Parameter order, when types produce a distinct signature.
//                         : Note : Constructor overloading cannot be achieved merely by changing parameter names or return type.
//                         : Ambiguous constructor overloading : Test(String str) {} & Test(Integer i) {} & void main() { new Test(null); } - Cause compilation error, as because null can be passed to either String or Integer, and neither parameter type is more specific than the other in this situation.

// Constructor Chaining : Constructor chaining means invoking one constructor from another constructor to reuse initialization logic or invoke a superclass constructor.
//                      : Java supports constructor chaining through two keywords : this() & super()
//                      : this() : calling another constructor in the same class
//                               : Rules : In traditional Java constructor syntax, it must be the first statement in the constructor.
//                                       : A constructor can invoke only one constructor through this() or super() as its explicit constructor invocation.
//                                       : Constructor chaining must eventually reach a constructor that does not invoke another constructor in the same class through this().
//                                       : Recursive constructor invocation is illegal
//                                       : You cannot use this() from a static context
//                               : Note : Traditional constructor syntax requires this() or super() at the beginning.
//                                      : Modern Java versions supporting flexible constructor bodies allow certain statements before an explicit constructor invocation, but they have restrictions. For interviews, understand the traditional rule first and know that the modern exception exists.
//                      : super() : invokes the constructor of the immediate superclass.
//                                : Why? The Employee constructor invokes the Person constructor first through super(name). The superclass portion of the object is initialized before the subclass constructor continues with its own initialization.
//                                : Questions : Question 1 : What happens if you don't write super()?
//                                                         : Answer : Java normally inserts an implicit no-argument superclass constructor invocation when no explicit constructor invocation is provided and the constructor body follows the traditional rules.
//                                            : Question 2 : What if the parent doesn't have a no-argument constructor?
//                                                         : Answer : Then Parent() would not work, then you have to either create a default constructor in the parent class, or need to provide the parameters in the super() call
//                      : Important Note : A constructor can use this() or super() for explicit constructor invocation, but not both in the same constructor under traditional syntax.
//                                       : Child() { this(10); super(); } - It fails because of two rules : In Java, either this() or super() must be the very first statement inside a constructor body. Because a constructor can only have one "first" statement, you cannot place both in the same constructor.
//                                                                                                        : When you call this(10), you are instructing the compiler to immediately jump to the overloaded Child(int x) constructor within the same class.
//                                                                                                        : That target constructor (Child(int x)) is then responsible for chaining up to the superclass (either implicitly or via its own explicit super() call).
//                                                                                                        : Trying to invoke super() explicitly right after this(10) results in a compilation error: call to this must be first statement in constructor.

// The "this" keyword : The this keyword refers to the current object instance in an instance context.
//                    : Usecase : Resolving variable shadowing : When a constructor or method parameter has the same name as an instance field, this helps distinguish them.
//                              : Calling another instance method : You can use this.display() to explicitly invoke an instance method on the current object.
//                              : Passing the current object as an argument : Printer.print(this); - Here, this passes the current Student object to the Printer class.
//                              : Returning the current object : return this;
//                    : Questions : Question 1 : Can you use this inside a static method?
//                                             : Answer : No, because static method belongs to the class, not to a specific object instance. Therefore, there is no implicit current object.

// ------------------------------------------------- Instance Initializer Blocks ------------------------------------------------------------->
// An instance initializer block is a block of code written inside a class without a method, constructor or static declaration.
// Usecase : Common initialization logic shared across constructors.
//         : Initialization that runs for each object creation.
//         : Initialization that must execute before the constructor body.

// Variations : Multiple instance initializer blocks : Instance initializer blocks execute in their textual order of appearance within the class.
//            : Instance blocks and constructors : Instance initialization blocks execute before any constructor runs

// ------------------------------------------------- Static Initializer Blocks ------------------------------------------------------------->
// A static initializer block is a block of code declared using the static keyword. It is used to initialize class-level state or perform class initialization logic.
// More Information : Execution Order : Static block -> Instance Initialization block -> Constructor body
//                  : Execution State : Static block executes once per class initialization
//                                    : Instance block executes once per object construction
//                  : Multiple static blocks : Static blocks execute in textual order within a class during class initialization.
//                  : Static block with static variables : static blocks handles & initializes the class-level variables only & no instance variable

// ------------------------------------------------- Object Initialization ------------------------------------------------------------->
// Object initialization order : Consider a class with "age" instance variable initiated three times, firstly normally through instance field initialization with value 20, then instance initialization block with value 25 & constructor body with value 30.
//                             : What will be the final value? It will be "30", because, the constructor assignment executes after the instance field initializer and instance initializer block.

// Initialization order with inheritance : Consider a child class & parent class. Child class has a simple instance block & a constructor & same with its parent class.
//                                       : What will execute first? Firstly the parent's instance block -> parent's constructor -> child's instance block -> child's constructor. Because, the object belongs to Child, but it includes both the superclass and subclass portions.

// ---------------------------------- Complete Initialization Execution Order (Static, Instance, Constructor, Inheritance) ------------------------------------------------------------->
// Scenario : Parent class : Static block, Instance block, Constructor body
//          : Child class : Static block, Instance block, Constructor body

// Output : First Object Creation : 1. Parent class initializes
//                                : 2. Parent static block executes
//                                : 3. Child class initializes
//                                : 4. Child static block executes
//                                : 5. Object memory is allocated
//                                : 6. Parent instance block executes
//                                : 7. Parent constructor executes
//                                : 8. Child instance block executes
//                                : 9. Child constructor executes
//        : Second Object Creation : 1. The classes have already been initialized
//                                 : 2. Therefore : Static blocks don't execute again
//                                                : Instance blocks execute again
//                                                : Constructors execute again
//        : Overall : Only static block & static fields are initialized once during class initialization. Rest all are executed again and again on object creation

// Questions : Question 1 : What happens if you call an overridable method inside a constructor?
//                        : Scenario : Parent class : parent() constructor with overridable diplay method called inside the constructor body & a default implementation of display()
//                                   : Child class : child() constructor with overrided display method
//                                   : Answer : Sequence of execution - Memory is allocated for the complete Child object.
//                                                                    - The Child field x receives its default value of 0.
//                                                                    - The superclass constructor starts executing.
//                                                                    - The superclass constructor calls display().
//                                                                    - Java uses dynamic dispatch and calls the overridden method in Child.
//                                                                    - The Child field initializer x = 10 hasn't executed yet.
//                                                                    - The method prints 0.
//                                            : Overall, never casually call overridable methods from constructors.
//           : Question 2 : Can constructors be private?
//                        : Answer : Yes, popular implementations are during creating util classes, singleton design patterns, factory bases object creation etc
//           : Question 3 : Can constructors be inherited?
//                        : Answer : No. Constructors are not inherited.
//                                 : However, the compiler may provide a default constructor for Child, and that constructor invokes the superclass constructor.
//           : Question 4 : Can constructors be overridden?
//                        : Answer : No, only overloading
//           : Question 5 : Can constructors be abstract, static, synchronised or final?
//                        : Answer : No, only access modifiers
//           : Question 6 : Can a constructor throw exceptions?
//                        : Answer : Yes, You can declare checked or unchecked exceptions in constructors.
//                                 : The object construction may fail, and the caller must handle or propagate checked exceptions as required.
//                                 : This is important when initialization requires operations that can fail, although constructor design should avoid overly complicated initialization logic.
//           : Question 7 : Can a constructor have a return statement?
//                        : Answer : A constructor can use a bare return; to exit early, but it cannot return a value.
//           : Question 8 : Can an object be created without new?
//                        : Answer : Yes, through several mechanisms.
//                                 : Popular ways - Reflection, Deserialization, Cloning & Factory methods that internally create objects.

// --------------------------------------------------- Encapsulation ------------------------------------------------------------->
// Def : Encapsulation is the process of bundling data (variables) and the methods that operate on that data into a single unit (class), while restricting direct access to the internal data.
//     : In simple words : Keep class variables private.
//                       : Provide controlled access through methods, getters and setters
//                       : Decide how other classes can read or modify your data.
//     : Overall, Encapsulation protects the object's internal state and ensures that changes happen through controlled operations.

// More Info : Access Modifiers : private, default, protected, public - Already aware
//           : Questions : Question 1 : Why should fields not always be publicly exposed?
//                                    : Answer : Causes problems like, no validation, no control over modification, business rules can be violated, internal implementation becomes dependent on external classes & future changes become difficult.

// Immutable Objects 