# Chapter 6: Methods

> **Status:** In Progress (just started)

## Summary



## Contents

- [`examples/`](examples/) — Chapter listings (`Listing6_6.java`).
- [`exercises/`](exercises/) — Solved exercises *(in progress)*:
  - [`Exercise5_18.java`](exercises/Exercise5_18.java) — Password validation (`isValidPassword`).
  - [`Exercise6_20.java`](exercises/Exercise6_20.java) — Count letters in a string (`countLetters`).
  - [`Exercise6_26.java`](exercises/Exercise6_26.java) — Palindromic primes (`printPalindromicPrimes`).

## Notes


## 1. Core Concepts

### Defining a Method
A method is a collection of statements grouped together to perform an operation.

```java
modifier returnValueType methodName(list of parameters) {
    // Method body
}
```

* **Method Header:** Modifiers (e.g., `public static`), return value type, method name, and parameters.
* **Method Signature:** The combination of the **method name** and the **parameter list** (e.g., `max(int, int)`). *Note: The return type is NOT part of the signature.*
* **Formal Parameters:** Variables defined in the method header.
* **Actual Parameters (Arguments):** Values passed to the method when it is invoked.

### Value-Returning vs. `void` Methods
* **Value-Returning Method:** Returns a value of a specific data type using the `return` keyword. Its call is typically treated as a value (e.g., `int z = max(x, y);`).
* **`void` Method:** Does not return a value. Its call must be a standalone statement (e.g., `printGrade(85.5);`). A `return;` statement (with no value) can still be used to exit the method early.

### The Call Stack & Activation Records
* Every time a method is invoked, the JVM creates an **activation record** (or *stack frame*) containing its parameters and local variables, and pushes it onto the **call stack**.
* The call stack operates in a **LIFO (Last-In, First-Out)** manner.
* When a method finishes, its activation record is popped (removed) from the stack, freeing its memory and returning control to the caller.

### Passing Arguments by Value
* **Java is strictly Pass-by-Value.**
* When you pass a primitive argument to a method, a **copy** of its value is passed to the parameter.
* Modifying the parameter inside the method **does not** affect the original variable outside the method.

### Method Overloading
* Defining multiple methods with the **same name** in the same class, as long as they have **different parameter lists** (different number of parameters, different data types, or different order of types).
* The Java compiler determines which method to invoke based on the most specific match.

### Scope of Local Variables
* A **local variable** is a variable defined inside a method.
* Its **scope** starts from its declaration and continues to the end of the block (`{ ... }`) that contains it.
* A parameter is actually a local variable whose scope is the entire method.
* A variable declared in the initial-action part of a `for` loop header has its scope limited to the entire loop.

---

## 2. Useful Applications & Best Practices

### Code Modularization & Stepwise Refinement
* **Divide and Conquer:** Break large, complex problems into smaller, manageable subproblems, each solved by a dedicated method (e.g., building a calendar program by separating `printMonthTitle`, `printMonthBody`, `getStartDay`, and `isLeapYear`).
* **Top-Down Design:** Start with the main problem (`main`) and design helper methods as needed.
* **Bottom-Up Implementation:** Implement and test small, independent helper methods first before integrating them.

### Code Reusability
* Write a method once and reuse it across different parts of the program or even in other classes (using `ClassName.methodName(arguments)` for `static` methods).
* **Common utility examples from Ch. 6:** Greatest Common Divisor (`gcd`), Prime Number checker (`isPrime`), Hex-to-Decimal converter, and Random Character generators.

### Information Hiding & Abstraction
* **Black-Box Concept:** A user of a method only needs to know *what* the method does (its header/contract), not *how* it is implemented internally.
* Makes code easier to read, debug, and maintain—you can optimize a method's internal logic without breaking the rest of the program.

---

## 3. Common Errors & Pitfalls

### 1. Missing `return` Statement in Value-Returning Methods
Every possible execution path in a value-returning method must end with a `return` statement.
```java
// COMPILE ERROR: What if n == 0?
public static int sign(int n) {
    if (n > 0) return 1;
    else if (n < 0) return -1;
}
```

### 2. Expecting "Pass-by-Reference" Behavior (The `swap` Trap)
Trying to swap two primitive variables inside a method will fail because only copies of the values are swapped.
```java
public static void swap(int n1, int n2) {
    int temp = n1;
    n1 = n2;
    n2 = temp;
}
// Calling swap(a, b) leaves 'a' and 'b' completely unchanged!
```

### 3. Overloading Only by Return Type
Because the return type is not part of the method signature, you **cannot** overload methods that differ only in their return type.
```java
// COMPILE ERROR: Duplicate method
public static int compute(int a) { ... }
public static double compute(int a) { ... }
```

### 4. Ambiguous Invocation in Method Overloading
Occurs when two or more overloaded methods match a call equally well, and the compiler cannot decide which one is more specific.
```java
public static double max(int num1, double num2) { ... }
public static double max(double num1, int num2) { ... }

// COMPILE ERROR: Ambiguous invocation!
max(1, 2);
```

### 5. Misusing `void` Methods
* Attempting to assign a `void` method call to a variable or print it:
  `System.out.println(printGrade(78.5)); // COMPILE ERROR`
* Attempting to return a value from a `void` method:
  `return 5; // COMPILE ERROR inside a void method`

### 6. Variable Scope & Redefinition Errors
* **Redeclaring a local variable** in a nested block inside the same method is illegal in Java:
  ```java
  public static void test() {
      int x = 1;
      for (int i = 0; i < 5; i++) {
          int x = 2; // COMPILE ERROR: variable x is already defined
      }
  }
  ```
* *Exception:* You **can** declare local variables with the same name in **non-nested** blocks (e.g., two separate `for` loops one after another).

### 7. `StackOverflowError`
Happens when methods call each other (or themselves) infinitely without returning, exhausting the memory allocated for the call stack.

---