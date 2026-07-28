import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * NotesApp - A simple text-based notes manager.
 *
 * Demonstrates:
 *  - Writing notes to a file using FileWriter
 *  - Reading notes from a file using FileReader + BufferedReader
 *  - Basic menu-driven console interaction
 *
 * Notes are stored in "notes.txt" in the same directory as this program.
 */
public class NotesApp {

    // Name of the file where notes are persisted
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            
            System.out.println("===================================");
            System.out.println("      Welcome to Java Notes App     ");
            System.out.println("===================================");
            
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                
                switch (choice) {
                    case "1":
                        addNote(scanner);
                        break;
                    case "2":
                        viewNotes();
                        break;
                    case "3":
                        clearNotes();
                        break;
                    case "4":
                        System.out.println("Goodbye! Your notes are saved in " + FILE_NAME);
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 4.\n");
                }
            }
        }
    }

    /**
     * Displays the main menu options.
     */
    private static void printMenu() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Add a new note");
        System.out.println("2. View all notes");
        System.out.println("3. Clear all notes");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Prompts the user for a note and appends it to the notes file
     * using FileWriter in append mode.
     */
    private static void addNote(Scanner scanner) {
        System.out.print("Enter your note: ");
        String note = scanner.nextLine();

        // The 'true' argument enables append mode so existing notes aren't overwritten
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(note);
            writer.write(System.lineSeparator());
            System.out.println("Note saved successfully!\n");
        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }

    /**
     * Reads and displays all notes from the file using
     * FileReader wrapped in a BufferedReader for efficient line-by-line reading.
     */
    private static void viewNotes() {
        System.out.println("\n----- Your Notes -----");

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int count = 1;
            boolean hasNotes = false;

            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    System.out.println(count + ". " + line);
                    count++;
                    hasNotes = true;
                }
            }

            if (!hasNotes) {
                System.out.println("(No notes yet. Add one from the menu!)");
            }

        } catch (IOException e) {
            // This typically happens if the file doesn't exist yet
            System.out.println("(No notes found yet. Add your first note from the menu!)");
        }

        System.out.println("-----------------------");
    }

    /**
     * Clears all notes by overwriting the file with empty content.
     * Using FileWriter without 'append=true' truncates the file.
     */
    private static void clearNotes() {
        try (FileWriter writer = new FileWriter(FILE_NAME, false)) {
            writer.write(""); // Overwrite with empty content
            System.out.println("All notes cleared.\n");
        } catch (IOException e) {
            System.out.println("Error clearing notes: " + e.getMessage());
        }
    }
}