# Java Learning Journey — Y. Daniel Liang

![Java](https://img.shields.io/badge/Java-JDK%2026-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20Progress-2ea44f?style=for-the-badge)
![Book](https://img.shields.io/badge/Book-Y.%20Daniel%20Liang-007396?style=for-the-badge)

Personal study repository tracking my progress through ***Introduction to Java Programming and Data Structures*** by **Y. Daniel Liang**. It organizes chapter-by-chapter study notes, textbook examples, solved exercises, and an evolving hands-on project.

---

## Goal

Build a strong foundation in **Java**, object-oriented programming, data structures, and concurrency through consistent practice: active reading, solving exercises without shortcuts, debugging with breakpoints, and iteratively evolving a real console application.

---

## Repository Structure

```text
java-liang-journey/
├── chapters/                  # Progress organized by book chapter
│   ├── ch02/                  # Ch. 2: Elementary Programming
│   │   ├── README.md          # Chapter notes and summary
│   │   ├── examples/          # Book examples and case studies
│   │   └── exercises/         # Solved chapter exercises
│   ├── ch03/                  # Ch. 3: Selections
│   ├── ch04/                  # Ch. 4: Mathematical Functions, Characters, and Strings
│   ├── ch05/                  # Ch. 5: Loops
│   ├── ch06/                  # Ch. 6: Methods
│   └── chXX/                  # Upcoming chapters...
├── notes/                     # Templates and cross-chapter reference notes
│   └── CHAPTER_TEMPLATE.md    # Markdown template for chapter notes
├── projects/                  # Evolving project (v1, v2, v3) and mini-projects
│   └── README.md
├── .gitignore
└── README.md
```

---

## Book Progress

> **Current progress:** `5 / 24` core chapters completed (`21%`)

### Initial Foundation (Completed)
| Ch. | Topic | Status | Directory |
| :---: | :--- | :---: | :--- |
| 1 | Introduction to Computers, Programs, and Java | Completed | — |
| 2 | Elementary Programming | Completed | [`chapters/ch02`](chapters/ch02/) |
| 3 | Selections | Completed | [`chapters/ch03`](chapters/ch03/) |

### Phase 1: Basic Modularity and Complexity Control
| Ch. | Topic | Status | Directory |
| :---: | :--- | :---: | :--- |
| 4 | Mathematical Functions, Characters, and Strings | Completed | [`chapters/ch04`](chapters/ch04/) |
| 5 | Loops | Completed | [`chapters/ch05`](chapters/ch05/) |
| 6 | Methods | In Progress | [`chapters/ch06`](chapters/ch06/) |
| 7 | Single-Dimensional Arrays | Pending | — |
| 8 | Multidimensional Arrays | Pending | — |

### Phase 2: Object-Oriented Design
| Ch. | Topic | Status | Directory |
| :---: | :--- | :---: | :--- |
| 9 | Objects and Classes | Pending | — |
| 10 | Object-Oriented Thinking | Pending | — |
| 11 | Inheritance and Polymorphism | Pending | — |
| 12 | Exception Handling and Text I/O | Pending | — |
| 13 | Abstract Classes and Interfaces | Pending | — |

> *Note: Chapters 14–16 (JavaFX) are skipped for now; Chapter 17 (Binary I/O) is optional.*

### Phase 3: Recursion, Generics, and Collections
| Ch. | Topic | Status | Directory |
| :---: | :--- | :---: | :--- |
| 18 | Recursion | Pending | — |
| 19 | Generics | Pending | — |
| 20 | Lists, Stacks, Queues, and Priority Queues | Pending | — |
| 21 | Sets and Maps | Pending | — |

### Later Stage: Advanced Data Structures and Concurrency
| Ch. | Topic | Status | Directory |
| :---: | :--- | :---: | :--- |
| 22 | Developing Efficient Algorithms (Big-O) | Pending | — |
| 23 | Sorting | Pending | — |
| 24 | Implementing Lists, Stacks, Queues, and Priority Queues | Pending | — |
| 25 | Binary Search Trees (BST) | Pending | — |
| 26 | AVL Trees | Pending | — |
| 27 | Hashing | Pending | — |
| 28 | Graphs and Applications | Pending | — |
| 32 | Multithreading and Parallel Programming | Pending | — |

---

## Evolving Project

Concepts from the book are consolidated into a practical project that grows across versions in [`projects/`](projects/):

- [ ] **v1 (Phase 1):** Console application built with well-separated methods and arrays.
- [ ] **v2 (Phase 2):** Refactored to OOP using classes, interfaces, custom exceptions, and text/CSV file persistence.
- [ ] **v3 (Phase 3):** Migrated to standard collections (`List`, `Set`, `Map`), JUnit 5 unit tests, and SQLite persistence (JDBC).

---

## Running the Exercises

Requires **JDK 25+** (currently running on **OpenJDK 26**).

Run a single-file program directly from the repository root:

```bash
java chapters/ch04/exercises/Exercise4_02.java
```

Or compile and run with packages from the root directory:

```bash
javac -d out chapters/ch02/exercises/Exercise02_01.java
java -cp out chapters.ch02.exercises.Exercise02_01
```

---

## Repository Conventions

- **Packages:** `chapters.chXX.exercises` and `chapters.chXX.examples`.
- **Chapter Notes:** Each chapter has a `README.md` created from [`notes/CHAPTER_TEMPLATE.md`](notes/CHAPTER_TEMPLATE.md) written in my own words.
- **Suggested Commits:**
  - `docs(ch05): add chapter 5 notes`
  - `feat(ch05): solve exercises 5.1 and 5.17`
  - `feat(project-v1): implement inventory console menu`
