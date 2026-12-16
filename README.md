# University Course Registration System
NAME: YAP JUN HANG  
MATRIC NUMBER: 305763

## Individual Assignment 1 – Real-Time Programming

A Java-based console application developed to demonstrate the use of **Java Concurrent Collections and Parallel Streams** through a University Course Registration System.

## 1. Project Overview

The University Course Registration System demonstrates how concurrent collections can be used to manage student registration records and course information safely and efficiently.

The application integrates five programming tasks into one menu-driven console system. Each task demonstrates a different concurrent collection or parallel processing technique provided by the Java Collections Framework and Stream API.

This repository also includes the assignment answer sheet in PDF format, which documents the individual task implementations and their corresponding explanations.

## 2. Objectives

The objectives of this assignment are to:

- Understand the concept and usage of Java concurrent collections.
- Implement thread-safe data structures for managing registration information.
- Perform insertion, retrieval, searching, updating, and deletion operations.
- Understand how concurrent collections handle duplicate elements.
- Demonstrate the FIFO (First-In, First-Out) principle using a concurrent queue.
- Apply parallel streams to process and analyse registration data.
- Observe worker thread execution during parallel processing.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| IntelliJ IDEA | Integrated Development Environment (IDE) |
| Git | Version control |
| GitHub | Source code repository |

## 4. Project Structure

```text
Individual_Assignment_1_REAL-TIME PROGRAMMING/
│
├── documents/
│   └── Answer_Sheet.pdf
│
├── src/
│   └── Assignment_1/
│       ├── Main.java
│       ├── Task_1.java
│       ├── Task_2.java
│       ├── Task_3.java
│       ├── Task_4.java
│       └── Task_5.java
│
├── .gitignore
└── Individual_Assignment_1_REAL-TIME PROGRAMMING.iml
```

## 5. System Features and Implementation

### Task 1 – Concurrent List

**Collection:** `CopyOnWriteArrayList<String>`

This task demonstrates how a concurrent list manages course registration records.

Implemented operations:

- Initialize 60 course records.
- Display all course records.
- Retrieve the total number of records.
- Check whether a specific course exists using `contains()`.
- Retrieve a course using its index with `get()`.

### Task 2 – Concurrent Set

**Collection:** `CopyOnWriteArraySet<String>`

This task demonstrates how a concurrent set stores unique course codes without allowing duplicate elements.

Implemented operations:

- Initialize five unique course codes.
- Display all course codes.
- Retrieve the total number of unique course codes.
- Attempt to add an existing course code.
- Check whether a course code exists using `contains()`.
- Remove a course code using `remove()`.

The `add()` operation returns `false` when an element already exists in the Set.

### Task 3 – Concurrent Map

**Collection:** `ConcurrentHashMap<String, String>`

This task demonstrates how student matriculation numbers can be associated with their registered course codes.

Implemented operations:

- Initialize 50 student registration records.
- Display student matriculation numbers.
- Retrieve a student's registered course using `get()`.
- Check whether a student record exists using `containsKey()`.
- Update a student's registered course using `replace()`.
- Delete a student registration using `remove()`.
- Display all registered records and their total count.

The matriculation number acts as the key, while the registered course code acts as the value.

### Task 4 – Concurrent Queue

**Collection:** `ConcurrentLinkedQueue<String>`

This task demonstrates how registration requests can be processed according to the FIFO principle.

Implemented operations:

- Initialize registration requests.
- Display the first request using `peek()`.
- Process registration requests using `poll()`.
- Remove processed requests from the queue.
- Display a message when no registration requests remain.

The queue processes requests in the order they were inserted.

### Task 5 – Parallel Stream

**Concept:** Java Parallel Streams

This task demonstrates parallel processing by analysing the student registration data from Task 3.

Implemented operations:

- Retrieve the existing student registration records.
- Display registration records using `parallelStream()`.
- Display the executing thread names.
- Count the number of students registered for each course.
- Identify the most popular course based on registration count.

The implementation uses `groupingByConcurrent()` to group and count registrations concurrently.

**Important:** This task reuses the same `ConcurrentHashMap` created in Task 3. It does not generate a separate registration dataset.

## 6. System Integration

All five tasks are integrated into a single menu-driven application through `Main.java`.

The main program creates and manages the concurrent collections and passes them to their respective task classes.

The application provides the following menu:

```text
==========================================
   UNIVERSITY COURSE REGISTRATION SYSTEM
==========================================
1. Manage Registration Records (List)
2. Manage Unique Course Codes (Set)
3. Manage Student Registrations (Map)
4. Process Registration Requests (Queue)
5. Analyse Registration Data (Parallel Stream)
0. Exit
==========================================
```

Each menu option invokes its corresponding task class.

## 7. Assignment Answer Sheet (PDF)

The repository includes the assignment answer sheet in PDF format for reference.

The answer sheet contains the individual task implementations, code explanations, and relevant demonstrations for the five assignment requirements.

**To access the answer sheet:**

1. Open the `documents` folder in this GitHub repository.
2. Select `Answer_Sheet.pdf`.
3. Click **View raw** or **Download** to view or save the PDF.

## 📄 Assignment Answer Sheet

**[View Assignment Answer Sheet (PDF)](documents/STIWK3014_REAL-TIME_PROGRAMMING_ASSIGNMENT_1_YAP_JUN_HANG_305763.pdf)**

**Note:** The answer sheet presents the individual task implementations for the assignment questions, while the Java source code in `src/Assignment_1/` contains the integrated version of the complete application.

## 8. How to Run the Application

1. Clone or download this GitHub repository.
2. Open IntelliJ IDEA.
3. Select **Open** and choose the downloaded project folder.
4. Allow IntelliJ IDEA to load and configure the Java project.
5. Navigate to `src/Assignment_1/Main.java`.
6. Run the `main()` method.
7. Select an option from the console menu to execute the corresponding task.

## 9. GitHub Repository

**Repository:** University Course Registration System

**GitHub URL:**

https://github.com/junhang101/university-course-registration-system

## 10. Conclusion

This assignment demonstrates the practical implementation of Java concurrent collections and parallel streams in a university course registration scenario.

By integrating `CopyOnWriteArrayList`, `CopyOnWriteArraySet`, `ConcurrentHashMap`, and `ConcurrentLinkedQueue`, the application demonstrates different approaches to managing shared data safely in concurrent environments.

Furthermore, the use of parallel streams illustrates how registration data can be processed and analysed using multiple worker threads.

Overall, this project provides practical experience in Java concurrency, collection management, parallel processing, and software development.
