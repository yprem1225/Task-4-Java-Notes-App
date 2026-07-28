# Java Notes App

A simple text-based notes manager built in Java to demonstrate file I/O operations. Add, view, and clear notes — all persisted to a local text file using `FileReader` and `FileWriter`.

## Features

- **Add notes** — Save new notes that persist between runs
- **View notes** — Read and display all saved notes
- **Clear notes** — Wipe all saved notes
- **Persistent storage** — Notes are saved to `notes.txt` in the project directory

## Tech Stack

- Java (JDK 8+)
- Core `java.io` classes: `FileReader`, `FileWriter`, `BufferedReader`

## Getting Started

### Prerequisites

- [Java JDK](https://www.oracle.com/java/technologies/downloads/) installed (version 8 or higher)
- A terminal or an IDE like VS Code

### Running the App

1. Clone the repository
   ```bash
   git clone https://github.com/your-username/java-notes-app.git
   cd java-notes-app
   ```

2. Compile the program
   ```bash
   javac NotesApp.java
   ```

3. Run the program
   ```bash
   java NotesApp
   ```

4. Follow the on-screen menu to add, view, or clear notes.

## How It Works

| Component | Purpose |
|---|---|
| `FileWriter` | Writes notes to `notes.txt` (append mode for adding, overwrite mode for clearing) |
| `FileReader` + `BufferedReader` | Reads notes back from `notes.txt`, line by line |
| `try-with-resources` | Automatically closes file streams, even if an error occurs |
| `IOException` handling | Gracefully handles the case where `notes.txt` doesn't exist yet |

Notes are stored as plain text, one note per line, in `notes.txt`. This file is created automatically the first time you add a note.

## Project Structure

```
java-notes-app/
├── NotesApp.java   # Main application source code
├── notes.txt       # Auto-generated file where notes are stored (created on first run)
└── README.md       # Project documentation
```

## Learning Outcome

This project demonstrates how to persist data in Java using core file I/O classes, without relying on a database — a good starting point for understanding file streams, buffering, and resource management in Java.

## License

This project is open source and available for personal or educational use.