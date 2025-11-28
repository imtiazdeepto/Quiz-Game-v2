# Java Quiz Game - Design Patterns Project

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/Design_Pattern-Factory-blue?style=for-the-badge" alt="Factory"/>
  <img src="https://img.shields.io/badge/Design_Pattern-Singleton-green?style=for-the-badge" alt="Singleton"/>
  <img src="https://img.shields.io/badge/OOP-Interface-orange?style=for-the-badge" alt="OOP"/>
</p>

A console-based interactive quiz application demonstrating **Factory Pattern**, **Singleton Pattern**, and core **Object-Oriented Programming** concepts in Java.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Design Patterns](#design-patterns)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [How to Use](#how-to-use)
- [JSON File Format](#json-file-format)
- [Class Descriptions](#class-descriptions)
- [Design Pattern Explanation](#design-pattern-explanation)
- [OOP Concepts](#oop-concepts)
- [Screenshots](#screenshots)
- [Future Enhancements](#future-enhancements)
- [Troubleshooting](#troubleshooting)
- [Contributing](#contributing)
- [License](#license)

---

## 🎯 Overview

This **Java Quiz Game** is an educational project built to demonstrate practical implementation of design patterns and OOP principles. Users can test their Java programming knowledge through three types of questions: Multiple Choice, True/False, and Fill in the Blank.

### Why This Project?

- **Learn Design Patterns**: Hands-on implementation of Factory and Singleton patterns
- **Practice OOP**: Interface, Polymorphism, Encapsulation demonstrated
- **Real-world Application**: Menu-driven, user-friendly quiz system
- **Scalable Architecture**: Easy to extend with new question types

---

## ✨ Features

### Core Functionality

- ✅ **Three Question Types**
  - Multiple Choice Questions (MCQ) with 4 options
  - True/False Questions
  - Fill in the Blank Questions

- ✅ **Dynamic Question Loading**
  - Load questions from external JSON file
  - No code changes needed to add/modify questions
  - Easy content management

- ✅ **Customizable Quiz**
  - Choose number of questions: 5, 10, 15, 20, or All available
  - Random question selection
  - Different quiz every time

- ✅ **Smart Scoring System**
  - Real-time score tracking
  - Percentage calculation
  - Automatic grading:
    - 80%+ → EXCELLENT
    - 60-79% → GOOD
    - 40-59% → AVERAGE
    - Below 40% → NEEDS IMPROVEMENT

- ✅ **User-Friendly Interface**
  - Clean ASCII-based menu
  - Clear question display
  - Instant answer feedback
  - Replay capability

---

## 🏗️ Design Patterns

### 1. Factory Pattern (Creational)

**Implementation:** `QuestionFactory.java`

**Purpose:** Centralized object creation for all question types

**Benefits:**
- Encapsulates object creation logic
- Easy to add new question types
- Client code independent of concrete classes
- Single Responsibility Principle

**Usage Example:**
```java
// Instead of: new MCQQuestion(...)
Question q = QuestionFactory.createMCQ("Question?", "A", "B", "C", "D", "A");
```

### 2. Singleton Pattern (Creational)

**Implementation:** `GameManager.java`

**Purpose:** Ensure only one game instance exists

**Benefits:**
- Single point of control
- Global access to game state
- Resource efficiency (no duplicate objects)
- Prevents state conflicts

**Usage Example:**
```java
// Cannot do: new GameManager()
GameManager gm = GameManager.getInstance(); // Always returns same instance
```

---

## 📁 Project Structure

```
java-quiz-game/
│
├── 📄 Question.java                  # Interface - defines contract
├── 📄 MCQQuestion.java               # MCQ implementation
├── 📄 TrueFalseQuestion.java         # True/False implementation
├── 📄 FillInBlankQuestion.java       # Fill in Blank implementation
├── 📄 QuestionFactory.java           # Factory Pattern
├── 📄 QuestionLoader.java            # JSON loader utility
├── 📄 GameManager.java               # Singleton Pattern + Game logic
├── 📄 Main.java                      # Entry point
│
├── 📄 questions.json                 # Question database (60 questions)
├── 📄 README.md                      # This file
└── 📄 PRESENTATION.md                # Presentation slides
```

**Total:** 8 Java files + 1 JSON file

---

## 🚀 Installation & Setup

### Prerequisites

- **Java JDK 8 or higher**
- **IDE** (Eclipse, IntelliJ IDEA, NetBeans, VS Code) or Command Line

### Step 1: Clone/Download

```bash
# Option 1: Clone repository
git clone https://github.com/yourusername/java-quiz-game.git
cd java-quiz-game

# Option 2: Download ZIP and extract
```

### Step 2: Place Files

Ensure all files are in the same directory:
```
YourProjectFolder/
├── Question.java
├── MCQQuestion.java
├── TrueFalseQuestion.java
├── FillInBlankQuestion.java
├── QuestionFactory.java
├── QuestionLoader.java
├── GameManager.java
├── Main.java
└── questions.json  ← IMPORTANT: Same folder!
```

### Step 3: Compile

**Using Command Line:**
```bash
# Compile all Java files
javac *.java

# Verify .class files created
ls *.class  # Linux/Mac
dir *.class # Windows
```

**Using IDE:**
1. Create new Java project
2. Copy all `.java` files to `src` folder
3. Copy `questions.json` to project root
4. Build project (Ctrl+B in most IDEs)

### Step 4: Run

**Using Command Line:**
```bash
java Main
```

**Using IDE:**
1. Right-click `Main.java`
2. Select "Run As" → "Java Application"

---

## 🎮 How to Use

### First Launch

```
============================================
       JAVA QUIZ GAME v3.0
============================================
  Features:
  - Load from JSON file
  - Fill in the Blank questions
  - Choose question count (5/10/15/20)
============================================

📂 Loading questions from JSON file...

✅ Questions loaded successfully!
   MCQ: 20 questions
   True/False: 20 questions
   Fill in Blank: 20 questions
```

### Main Menu

```
============================================
       JAVA QUIZ GAME - MAIN MENU         
============================================
  1. MCQ Quiz (20 available)
  2. True/False Quiz (20 available)
  3. Fill in the Blank Quiz (20 available)
  4. Exit
============================================

Enter your choice (1/2/3/4):
```

### Selecting Quiz

```
========================================
  MCQ QUIZ
  Total available: 20
========================================
  How many questions do you want?
----------------------------------------
  [1] 5 questions
  [2] 10 questions
  [3] 15 questions
  [4] 20 questions
  [5] All questions (20)
========================================
Enter your choice (1-5):
```

### Taking Quiz

```
========================================
  MCQ QUIZ STARTING!
========================================
  Total questions: 10
  Good Luck!
========================================

Press Enter to start...

----------------------------------------
  Question 1 of 10
----------------------------------------
MCQ: What is the size of int in Java?
A) 8 bit
B) 16 bit
C) 32 bit
D) 64 bit
Your answer (A/B/C/D): C

✓ CORRECT! Well done!
Current score: 1/1
```

### Viewing Results

```
============================================
          QUIZ COMPLETED!
============================================
  Quiz Type    : MCQ
  Score        : 8 / 10
  Percentage   : 80.0%
============================================
  Grade        : EXCELLENT!
============================================

Press Enter to return to Main Menu...
```

---

## 📝 JSON File Format

### Structure

```json
{
  "questions": [
    {
      "type": "MCQ",
      "question": "What is the size of int in Java?",
      "optionA": "8 bit",
      "optionB": "16 bit",
      "optionC": "32 bit",
      "optionD": "64 bit",
      "answer": "C"
    },
    {
      "type": "TrueFalse",
      "question": "Java is platform independent",
      "answer": "true"
    },
    {
      "type": "FillInBlank",
      "question": "The entry point method in Java is ______",
      "answer": "main"
    }
  ]
}
```

### Adding New Questions

**MCQ Question:**
```json
{
  "type": "MCQ",
  "question": "Your question here?",
  "optionA": "Option A text",
  "optionB": "Option B text",
  "optionC": "Option C text",
  "optionD": "Option D text",
  "answer": "C"
}
```

**True/False Question:**
```json
{
  "type": "TrueFalse",
  "question": "Your statement here",
  "answer": "true"
}
```

**Fill in Blank Question:**
```json
{
  "type": "FillInBlank",
  "question": "Question with ______ blank",
  "answer": "expected answer"
}
```

### Current Question Database

- **20 MCQ Questions** - Java basics, OOP, syntax
- **20 True/False Questions** - Concepts, principles, facts
- **20 Fill in Blank Questions** - Keywords, methods, terms
- **Total: 60 Questions**

---

## 📚 Class Descriptions

### 1. Question.java (Interface)

**Purpose:** Defines the contract that all question types must follow

**Methods:**
- `void ask()` - Display the question
- `boolean checkAnswer(String userAnswer)` - Validate answer
- `String getCorrectAnswer()` - Return correct answer

**Why Interface?**
- Enables polymorphism
- Enforces consistency across question types
- Allows treating different questions uniformly

---

### 2. MCQQuestion.java

**Purpose:** Implements Multiple Choice Questions with 4 options

**Fields:**
- `questionText` - The question to display
- `optionA, optionB, optionC, optionD` - Four choices
- `correctAnswer` - Correct option (A/B/C/D)

**Called by:** `QuestionFactory.createMCQ()`

---

### 3. TrueFalseQuestion.java

**Purpose:** Implements True/False questions

**Fields:**
- `questionText` - The statement to evaluate
- `correctAnswer` - "true" or "false"

**Called by:** `QuestionFactory.createTrueFalse()`

---

### 4. FillInBlankQuestion.java

**Purpose:** Implements Fill in the Blank questions

**Fields:**
- `questionText` - Question with ______ blank
- `correctAnswer` - Expected answer

**Called by:** `QuestionFactory.createFillInBlank()`

---

### 5. QuestionFactory.java (Factory Pattern)

**Purpose:** Centralized creation of all question objects

**Methods:**
- `createMCQ()` - Creates MCQQuestion
- `createTrueFalse()` - Creates TrueFalseQuestion
- `createFillInBlank()` - Creates FillInBlankQuestion

**Why Factory?**
- Hides `new` keyword from client code
- Easy to add new question types
- Single Responsibility - object creation in one place

**Used by:** `QuestionLoader` when parsing JSON

---

### 6. QuestionLoader.java

**Purpose:** Loads and parses questions from JSON file

**Methods:**
- `loadFromFile(String filename)` - Main loading method
- `parseJSON()` - Custom JSON parser
- `extractFields()` - Extracts key-value pairs

**Why Custom Parser?**
- No external dependencies (no Gson/Jackson needed)
- Lightweight and project-specific
- Educational value

**Returns:** `Map<String, List<Question>>` with three lists

---

### 7. GameManager.java (Singleton Pattern)

**Purpose:** Controls entire game flow and state

**Singleton Implementation:**
```java
private static GameManager instance;  // Single instance
private GameManager() { }              // Private constructor
public static GameManager getInstance() // Access method
```

**Methods:**
- `loadQuestions()` - Load from JSON
- `startGame()` - Main menu loop
- `selectAndRunQuiz()` - Question count selection
- `runQuiz()` - Quiz execution
- `displayResults()` - Show score and grade

**Why Singleton?**
- Only one game instance needed
- Prevents state conflicts
- Global access point

---

### 8. Main.java

**Purpose:** Application entry point

**Responsibility:**
1. Display welcome message
2. Get GameManager instance (Singleton)
3. Load questions
4. Start game loop

**Flow:**
```java
Main → GameManager.getInstance() → loadQuestions() → startGame()
```

---

## 🎨 Design Pattern Explanation

### Factory Pattern Deep Dive

#### Problem Without Factory

```java
// BAD: Client code knows about all concrete classes
if (type.equals("MCQ")) {
    question = new MCQQuestion(text, a, b, c, d, ans);
} else if (type.equals("TrueFalse")) {
    question = new TrueFalseQuestion(text, ans);
} else if (type.equals("FillInBlank")) {
    question = new FillInBlankQuestion(text, ans);
}
// Client tightly coupled to concrete classes
```

#### Solution With Factory

```java
// GOOD: Client only knows about factory
Question question = QuestionFactory.createMCQ(text, a, b, c, d, ans);
// OR
Question question = QuestionFactory.createTrueFalse(text, ans);
// OR
Question question = QuestionFactory.createFillInBlank(text, ans);
// Client loosely coupled, depends on interface
```

#### Benefits Realized

1. **Easy to Add New Types**
   - Add new `createXYZ()` method
   - No changes in client code

2. **Centralized Logic**
   - All creation in one place
   - Easy to add validation

3. **Consistent Creation**
   - Factory ensures proper initialization
   - Reduces errors

---

### Singleton Pattern Deep Dive

#### Problem Without Singleton

```java
// BAD: Multiple instances possible
GameManager gm1 = new GameManager();
gm1.loadQuestions(); // Loads 60 questions

GameManager gm2 = new GameManager();
gm2.loadQuestions(); // Loads 60 questions AGAIN!

// Which instance has the score?
// Memory waste, state confusion
```

#### Solution With Singleton

```java
// GOOD: Only one instance
GameManager gm1 = GameManager.getInstance();
gm1.loadQuestions(); // Loads 60 questions once

GameManager gm2 = GameManager.getInstance();
// gm1 == gm2 (same object!)

// Shared state, single source of truth
```

#### Implementation Steps

1. **Private Static Instance**
   ```java
   private static GameManager instance;
   ```

2. **Private Constructor**
   ```java
   private GameManager() {
       // Cannot call: new GameManager()
   }
   ```

3. **Public Access Method**
   ```java
   public static GameManager getInstance() {
       if (instance == null) {
           instance = new GameManager();
       }
       return instance;
   }
   ```

#### Benefits Realized

1. **Single Point of Control**
   - One game state
   - One question pool
   - One score

2. **Resource Efficiency**
   - Questions loaded once
   - Memory saved

3. **Global Access**
   - Available anywhere via `getInstance()`

---

## 🎓 OOP Concepts

### 1. Interface (Question.java)

**Definition:** Contract that defines what methods a class must implement

**Benefits:**
- Loose coupling
- Multiple implementations
- Enables polymorphism

**In Our Project:**
```java
public interface Question {
    void ask();
    boolean checkAnswer(String userAnswer);
    String getCorrectAnswer();
}
```

Three classes implement this interface with different behaviors.

---

### 2. Polymorphism

**Definition:** Same method name, different behavior based on object type

**In Action:**
```java
List<Question> questions = new ArrayList<>();
questions.add(new MCQQuestion(...));
questions.add(new TrueFalseQuestion(...));
questions.add(new FillInBlankQuestion(...));

for (Question q : questions) {
    q.ask(); // Calls different ask() method for each type!
}
```

**Benefits:**
- Write once, works for all types
- Easy to add new types
- Clean, maintainable code

---

### 3. Encapsulation

**Definition:** Hiding internal data, exposing through methods

**In Our Project:**
```java
public class MCQQuestion implements Question {
    private String questionText;      // Hidden
    private String correctAnswer;     // Hidden
    
    public String getCorrectAnswer() { // Exposed
        return correctAnswer;
    }
}
```

**Benefits:**
- Data protection
- Controlled access
- Internal changes don't affect clients

---

### 4. Abstraction

**Definition:** Hiding complex implementation, showing only essentials

**In Our Project:**
- Interface `Question` hides implementation details
- Client code doesn't need to know how `ask()` works
- Just calls `q.ask()` and it works!

---

## 📸 Screenshots

### Welcome Screen
```
============================================
       JAVA QUIZ GAME v3.0
============================================
  Features:
  - Load from JSON file
  - Fill in the Blank questions
  - Choose question count (5/10/15/20)
============================================
```

### Main Menu
```
============================================
       JAVA QUIZ GAME - MAIN MENU         
============================================
  1. MCQ Quiz (20 available)
  2. True/False Quiz (20 available)
  3. Fill in the Blank Quiz (20 available)
  4. Exit
============================================
```

### Quiz in Progress
```
----------------------------------------
  Question 5 of 10
----------------------------------------
MCQ: Which keyword is used to inherit?
A) implement
B) inherits
C) extends
D) instanceof
Your answer (A/B/C/D): C

✓ CORRECT! Well done!
Current score: 5/5
```

### Results Screen
```
============================================
          QUIZ COMPLETED!
============================================
  Quiz Type    : MCQ
  Score        : 8 / 10
  Percentage   : 80.0%
============================================
  Grade        : EXCELLENT!
============================================
```

---

## 🚀 Future Enhancements

### Planned Features

1. **Additional Design Patterns**
   - Observer Pattern for score updates
   - Strategy Pattern for different scoring algorithms
   - Decorator Pattern for hints/bonuses

2. **New Question Types**
   - Matching questions
   - Multiple answer questions
   - Code snippet questions

3. **Database Integration**
   - Replace JSON with MySQL/PostgreSQL
   - JDBC connectivity
   - CRUD operations for questions

4. **User Management**
   - User registration/login
   - Profile management
   - Progress tracking

5. **Advanced Features**
   - Timer per question
   - Difficulty levels (Easy/Medium/Hard)
   - Hint system
   - Question categories
   - Leaderboard system

6. **GUI Version**
   - JavaFX interface
   - Interactive buttons
   - Visual progress bars
   - Sound effects

---

## 🐛 Troubleshooting

### Problem 1: "questions.json not found"

**Solution:**
```bash
# Check file location
ls questions.json  # Should be in same folder as .java files

# If using full path
# Change in GameManager.java:
QuestionLoader.loadFromFile("F:/Java/yourfolder/questions.json");
```

### Problem 2: "0 questions loaded"

**Causes:**
- Invalid JSON format
- Missing commas
- Wrong field names

**Solution:**
- Validate JSON at https://jsonlint.com/
- Check field names: `type`, `question`, `answer`
- Ensure all objects separated by commas

### Problem 3: Compilation Error

**Common Issues:**
- Java version too old (need Java 8+)
- Files in different folders
- Missing semicolons

**Solution:**
```bash
# Check Java version
java -version  # Should be 8 or higher

# Compile with verbose output
javac -verbose *.java
```

### Problem 4: Scanner Issues (Multiple nextLine() calls)

**Symptom:** Menu skips input

**Solution:** Already handled in code with proper scanner usage

### Problem 5: Unicode Characters Not Displaying

**Solution:** 
- Already fixed - using ASCII characters only
- If issues persist, check console encoding: `chcp 65001` (Windows)

---

## 🤝 Contributing

### How to Contribute

1. **Fork the repository**
2. **Create feature branch**
   ```bash
   git checkout -b feature/NewFeature
   ```
3. **Make changes**
4. **Commit with clear message**
   ```bash
   git commit -m "Add: New question type - Matching"
   ```
5. **Push to branch**
   ```bash
   git push origin feature/NewFeature
   ```
6. **Open Pull Request**

### Contribution Guidelines

- Follow existing code style
- Add comments for new methods
- Update README if adding features
- Test thoroughly before submitting

---

## 📄 License

This project is created for educational purposes as part of a Design Patterns course.

**MIT License** - Feel free to use, modify, and distribute with attribution.

---

## 👨‍💻 Author

**Project:** Java Quiz Game  
**Purpose:** Design Patterns Course Assignment  
**Language:** Java  
**Patterns:** Factory, Singleton  

**Contact:**
- GitHub: @imtiazdeepto(https://github.com/imtiazdeepto)
- Email: imtiazdeepto@gmail.com

---

## 🙏 Acknowledgments

- **Gang of Four** - Design Patterns book
- **Course Instructor** - Design Patterns guidance
- **Java Community** - Documentation and support

---

## 📊 Project Statistics

```
Lines of Code:     ~600
Java Files:        8
Design Patterns:   2 (Factory, Singleton)
OOP Concepts:      4 (Interface, Polymorphism, Encapsulation, Abstraction)
Question Types:    3 (MCQ, True/False, Fill in Blank)
Total Questions:   60 (20 each type)
Features:          7+ major features
```

---

## 🎯 Learning Outcomes

After completing this project, you will understand:

✅ Factory Pattern implementation and benefits  
✅ Singleton Pattern implementation and use cases  
✅ Interface-based programming  
✅ Polymorphism in action  
✅ File I/O and JSON parsing  
✅ Menu-driven application design  
✅ Object-oriented design principles  
✅ Software architecture patterns  

---

<p align="center">
  <b>⭐ If you found this project helpful, please give it a star! ⭐</b>
</p>

<p align="center">
  Made with ❤️ for learning Design Patterns in Java
</p>

---

**Last Updated:** 28-11-2025  
**Status:** ✅ Complete and Functional
