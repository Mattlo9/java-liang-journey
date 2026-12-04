# Chapter 5: Loops

> **Status:** In Progress (Theory completed; exercises pending)

## Summary

Working with repetition control structures in Java: `while`, `do-while`, and `for` loops, loop design strategies, sentinel-controlled loops, nested loops, minimizing numeric errors, and `break`/`continue` statements.

## Contents

- [`examples/`](examples/) — Chapter listings, checkpoints, and case studies (`Listing5_1.java`, `Listing5_4.java`, `Listing5_7.java`, `Listing_5_14.java`, `CheckPoint5_2_2.java`, `CheckPoint5_2_3.java`, `CaseOfStudy5_3.java`, `CaseOfStudy5_11_1.java`, `CaseOfStudy5_11_2.java`, `CaseOfStudy5_14.java`).
- [`exercises/`](exercises/) — Chapter exercises *(in progress — pending)*.

## Notes

## 5.1 Introduction

## 5.2 The `while` Loop
- It's important to make sure that the **loop-continuation-condition** eventually becomes `false` so the loop will terminate; otherwise, the loop will run forever (becoming an **infinite loop**).
- **Off-by-one error:** Occurs when the loop executes one more or one less time than intended.
  - **Example:** If you want to display `"Hello World"` 100 times rather than 101 times, you should write `count < 100` rather than `count <= 100`:

    ```java
    int count = 0;
    while (count < 100) {
        System.out.printf("%d Hello World\n", count + 1);
        count++;
    }
    ```

## 5.4 Loop Design Strategies
- The key to designing a loop is to identify the code that needs to be repeated and write a condition for terminating the loop.
- **Steps:**
  1. Identify the statements that need to be repeated.
  2. Wrap these statements in a loop.
  3. Code the **loop-continuation-condition** and add appropriate statements for controlling the loop.

## 5.5 Controlling a Loop with User Confirmation or a Sentinel Value
- Basically, it's a variable that allows you to decide whether to continue or not (for example, by offering user confirmation).
- It's important not to use **floating-point numbers** for equality checking in loop control. Because these types of variables are approximations for some values, using them could result in imprecise counter values and inaccurate results.

## 5.6 The `do-while` Loop
- It is the same as a `while` loop, except that it executes the loop body first and then checks the **loop-continuation-condition**.

## 5.7 The `for` Loop
- Ideal when the number of repetitions is known beforehand (counter-controlled loops).
- Combines initialization, loop-continuation-condition, and action-after-each-iteration in a single header: `for (initial-action; loop-continuation-condition; action-after-each-iteration)`.

## 5.8 Which Loop to Use?
- **`for` loop:** Best when the number of iterations is known in advance.
- **`while` loop:** Best when the number of iterations is not fixed (e.g., sentinel-controlled loops).
- **`do-while` loop:** Best when the loop body must execute at least once before testing the condition.

## 5.9 Nested Loops
- A loop placed inside the body of another loop (e.g., printing a multiplication table in `Listing5_7.java`).
- For each iteration of the outer loop, the inner loop executes completely.

## 5.10 Minimizing Numeric Errors
- Avoid using floating-point values as loop counters or for equality comparisons, as binary floating-point representation can introduce rounding errors. Prefer integer counters when possible.

## 5.12 Keywords `break` and `continue`
- **`break`:** Immediately terminates the innermost loop.
- **`continue`:** Skips the remaining statements in the current iteration and jumps to the next iteration (evaluating the condition in `while`/`do-while` or the update step in `for`).
