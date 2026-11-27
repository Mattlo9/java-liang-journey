# Chapter 5: Loops  
> **Status:** Completed

## Summary

Working with the `Math` class, character handling (`char`, Unicode, `Character`), `String` manipulation, and formatted console output.

## Contents

- [`examples/`](examples/) — Chapter case studies (`CaseOfStudy.java` – `CaseOfStudy4.java`).
- [`exercises/`](exercises/) — Solved exercises (`Exercise4_02.java`, `Exercise4_15.java`, `Exercise4_21.java`).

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