# 💬 AnonymousQuote4U
### An Anonymous Student Comment Board

AnonymousQuote4U is a Java-based console application where students can share funny comments, confessions, and messages about their classmates anonymously.

The project was developed to demonstrate practical applications of Object-Oriented Programming (OOP), Multithreading, Synchronization, and UUID-based anonymous identification in Java.

---

## ✨ Features

- **Anonymous ID Generation:** Generates a unique anonymous ID using UUID.
- **Student Management:** Stores student names and allows users to search for students.
- **Comment Management:** Stores comments with the target student's name, anonymous ID, and comment text.
- **Anonymous Comments:** Comments do not contain an author-name field.
- **Random Comment Reveal:** Automatically displays a random comment every 30 seconds.
- **Multithreading:** Uses a separate scheduled background worker while the main thread handles user interaction.
- **Synchronization:** Uses synchronized methods to manage shared comment data safely.

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Multithreading
- Synchronization
- UUID (Universally Unique Identifier)
- Java Collections Framework
- Scheduled Executor Service

---

## 📂 Project Structure

```text
AnonymousQuote4U/
│
├── src/
│   ├── board/
│   │   ├── Main.java
│   │   ├── Board.java
│   │   ├── Student.java
│   │   └── Comment.java
│   │
│   └── module-info.java
│
└── README.md
```

---

## 🧩 Four Main Java Classes

| Class | Responsibility |
|---|---|
| `Main.java` | Runs the menu, handles user input, and starts the scheduled task. |
| `Board.java` | Manages students and comments. |
| `Student.java` | Stores student information. |
| `Comment.java` | Stores the target student, anonymous ID, and comment text. |

---

## ⚙️ How It Works

1. The application starts and displays the main menu.
2. Users can search for students and manage comments.
3. When a comment is submitted, the application generates a unique anonymous ID.
4. The comment is stored under the target student's information.
5. A scheduled background task waits 30 seconds before revealing a random comment.
6. The task continues repeating every 30 seconds.

### 🧵 Multithreading Implementation

The application uses two main execution paths:

- **Main Thread:** Handles menu operations and console input.
- **Scheduled Background Worker:** Automatically selects and displays a random comment every 30 seconds.

Synchronization is implemented in `Board.addComment()` and `Board.getAllComments()` to protect access to shared comment data.

---

## 💾 Data Storage

Currently, the application stores comments and student information in memory.

There is no database or file-based save/load mechanism. Therefore, data is reset when the application exits.

---

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/THOUHID-Tech627/AnonymousQuote4U.git
```

2. Open Eclipse IDE.
3. Select **File → Import → Existing Projects into Workspace**.
4. Choose the cloned project folder.
5. Locate `Main.java` inside the `board` package.
6. Right-click and select **Run As → Java Application**.

---

## 👨‍💻 Team Members

| Name | Student ID |
|---|---|
| Sheikh Sayed | 0182510012101165 |
| Thouhid Azim Munna | 0182510012101168 |
| Mahfuj Jahed | 0182510012101148 |

---

## 🎓 Academic Project

Developed as part of the Object-Oriented Programming (OOP) course.

**Course Instructor:**  
Md. Jalal Uddin Chowdhury  
Lecturer, Department of CSE  
Leading University

---

## ❤️ A Little Note

"Life a etto serious hoye lab nai!"

Sometimes, a little anonymous fun makes student life more interesting.

---

⭐ If you like this project, consider giving the repository a star!

**Repository:** https://github.com/THOUHID-Tech627/AnonymousQuote4U
