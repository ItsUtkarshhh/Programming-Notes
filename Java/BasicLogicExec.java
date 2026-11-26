// ---------------------------------------- Operators ------------------------------------------------------------------------>
// Operators are symbols that perform operations on variables, values or expressions.
// Types : Arithematic : +, -, *, / & %
//       : Relational : ==, !=, <, >, >= & <=
//       : Logical : &&, || and !
//       : Assignment : =, +=, -=, /= and %= 
//       : Unary : +, -, ++, --, ! and ~
//       : Bitwise : &, |, ^ and ~
//       : Shift : <<, >>, >>>
//       : Ternary : condition ? valueIfTrue : valueIfFalse;

// Operator Precedence : Operator precedence determines which operators are grouped together when an expression contains multiple operators.
//                     : Review through Google whenever needed

// Caveats With Operators : Caveat 1 : Operator overloading with "+" - Java uses + for both addition and String concatenation.
//                        : Caveat 2 : You cannot chain relational comparisons like mathematical notation. Like 10 < x < 20 Its Invalid
//                        : Caveat 3 : Compound assignment operators can perform implicit narrowing conversions that a normal assignment wouldn't allow.
//                                   : Example : byte b = 10;
//                                             : b = b + 1; - Compilation error. But b += 1 - Allowed
//                                   : Why : b + 1 is evaluated as an int expression because of numeric promotion, and the normal assignment back to byte would require narrowing.
//                                         : However, b += 1 effectively includes the implicit conversion back to the left-hand type.
//                                         : It conceptually gets converted into "b = (byte) (b + 1);"

// Short Circuit Evaluation : Short-circuit evaluation means Java may skip evaluating the second operand if the first operand already determines the result.
//                          : Short Circuit AND : If the first operand is false, Java doesn't evaluate the second operand because the entire expression will be false.
//                          : Short-circuit OR : If the first operand is true, Java doesn't evaluate the second operand because the entire expression will be true.

// == vs .equals() : == with primitive types : For primitives, == compares their values.
//                 : == with reference types : For object references, == checks whether both references point to the same object.
//                 : .equals() with objects : .equals() is a method used to compare objects for equality according to the class's implementation of that method.
//                                          : Default implementation compares references, but can be overriden to compare values

// Null and .equals() : String name = null; name.equals("Java"); - This will throw a NullPointerException
//                    : Safer Approach : 1. "Java".equals(name); // return false
//                                     : 2. Objects.equals(name, "Java"); // return false

// ---------------------------------------- Control Flow ------------------------------------------------------------------------>
// Control flow statements determine the order in which Java statements are executed.
// Conditionals : if, else and else-if
//              : switch statements

// Modern Switch Expressions : Modern Java introduced enhanced switch syntax, including switch expressions, which allow switch to produce a value.
//                           : Arrow Syntax : "case 1 -> System.out.println("Monday");" - Remember no fall-through occurs with the arrow-style cases.
//                                          : No need to explicitly writing "break" after every case ends, hence no fall throughs
//                           : Switch expression : A switch can directly return a value.
//                                               : Example : String result = switch (day) { case 1 -> "Monday"; default -> "Invalid"; };
//                                               : Problem : A Switch Expression must cover every possible input (exhaustive). If you delete default -> "Invalid"; from your top example, your code will not compile because day is an int and could be 8 or -1.
//                                                         : A Switch Statement does not require a default case. If day is 99 and there is no default, it silently skips the whole block without any compiler warning.
//                           : Multiple labels : Can merge multiple cases to return a same value
//                                             : Example : String result = switch (day) { case 1, 2, 3, 4, 5 -> "Weekday"; default -> "Invalid"; };
//                           : Using "yield" : If a switch expression needs multiple statements inside a branch, use yield to return its value.
//                                           : Example : String result = switch (day) { case 1 -> "Monday"; case 3 -> { System.out.println("Processing Wednesday"); yield "Wednesday"; } };
//                                           : Only one yield statement can execute per case in switch expression

// Control Flow : for loop
//              : Enhanced for Loop (For-each) - Only problem if there is that you cannot get the index using this
//              : while loop
//              : do-while loop
//              : break statement - The break statement terminates the nearest enclosing loop or switch statement.
//              : labeled break - Java supports labeled break statements, which allow you to exit an outer loop from inside a nested loop (similar to goto statements in C++)
//              : continue - The continue statement skips the remaining statements in the current iteration and proceeds to the next iteration of the loop.
//              : labeled continue - This skips the remainder of the current outer-loop iteration and continues with the next outer iteration.
//              : Nested loops

// ---------------------------------------- Methods ------------------------------------------------------------------------>
// A method is a block of code that performs a particular task and can be called whenever required.

// Topics : Method Declaration
//        : Method Definition
//        : Method Invocation
//        : Parameters vs Arguments - Parameters are variables declared in a method definition. Arguments are the actual values supplied when calling the method.
//        : Return Types
//        : Method Overloading : Method overloading means defining multiple methods with the same name but different parameter lists in the same class.
//                             : Conditions of overloading - Change either of one is enough, Number of parameters, Parameter types & Parameter order
//                             : Overloading Ambiguity & Compile Error : void show(String s) {} & void show(Integer i) {} & d.show(null); // Ambiguous - Compile Error

// Varargs (Variable-Length Arguments)
// Varargs allow a method to accept a variable number of arguments of the same declared type.
// How they work : Varargs are treated as an array parameter.

// Pass By Value & Pass By References - Java is always pass by value

// Recursion Methods : Recursion occurs when a method calls itself to solve a problem.
//                   : A recursive method generally needs two things : Base case : A condition that stops recursion.
//                                                                   : Recursive case : A call that makes progress towards the base case.
//                   : Potential Issues : If recursion never reaches a base case, or the recursion is too deep for the available stack space, it can result in StackOverflowError.

// Static vs Instance Methods : Instance Methods : An instance method belongs to an object and generally requires an object to be invoked.
//                            : Static Methods : A static method belongs to the class.
//                            : Caveats : Caveat 1 : Static method cannot directly access instance variables. Because instance variables belongs to the object & a static method doesn't have an implicit object to access. So we can create an object to access the instance variables
//                                      : Caveat 2 : Static method can access static variables
//                                      : Caveat 3 : Instance methods can access both
//                                      : Caveat 4 : this cannot be used in static methods. Because "this" represents the current object, but a static method is not associated with an individual object.

// Method Signature : It includes Method Name, Parameter Types, Parameter Order only

// -------------------------------------------------------------------------------------------------------------------------------->