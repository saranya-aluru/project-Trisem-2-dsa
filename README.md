# DSA Quiz Assessment System

A console-based Java quiz application that demonstrates the practical use of fundamental data structures, including hash maps, arrays, Linkedlist and stack.

## Features

* 30-question question bank
* Random selection of 10 questions per quiz
* Multiple-choice questions
* Easy, Medium, and Hard modes
* Score and miss tracking
* Automatic pass/fail evaluation
* Session history using Stack

## Data Structures Used

| Data Structure   | Purpose                                      |
| ---------------- | -------------------------------------------- |
| **HashMap**      | Stores and retrieves the question bank       |
| **ArrayList**    | Stores question IDs for randomization        |
| **LinkedList**   | Maintains the selected quiz questions        |
| **Stack**        | Stores and reviews answer history using LIFO |
| **Custom Class** | Represents each question and its options     |

## How It Works
30 Questions
     ↓
HashMap
     ↓
Shuffle Question IDs
     ↓
Select 10 Questions
     ↓
LinkedList
     ↓
Take Quiz
     ↓
Calculate Score
     ↓
Store Results in Stack
     ↓
Display Final Result & History


## Difficulty Levels

| Level  | Maximum Misses |
| ------ | -------------: |
| Easy   |              7 |
| Medium |              5 |
| Hard   |              3 |

The current version uses difficulty to determine the maximum number of incorrect answers allowed.

## Complexity

* HashMap retrieval: **O(1)** average
* Shuffling questions: **O(n)**
* Quiz traversal: **O(k)**
* Stack push/pop: **O(1)**
* Overall: **O(n + k)** time
* Space: **O(n + k)**

Where `n` is the number of questions and `k` is the number of questions selected for the quiz.

## Getting Started

### Prerequisites

* Java JDK

### Run

--bash
javac DSAQuizSystem.java
java DSAQuizSystem


## Project Structure


DSAQuizSystem/
├── DSAQuizSystem.java
└── README.md


## Future Improvements

* Difficulty-specific question banks
* Timer-based quizzes
* Leaderboard
* Score persistence
* GUI version
* Performance statistics

## Author

**Saranya Aluru**
B.Tech — Artificial Intelligence and Data Science



*Built as a practical Java project to explore data structures and algorithmic concepts.*
