import java.util.List;
import java.util.Scanner;
import models.Notes;
import models.User;
import repository.NoteRepo;
import service.NoteService;
import service.NoteServiceImple;

public class Main {

    public static void main(String[] args)
    {
        NoteService service = new NoteServiceImple(new NoteRepo());
        User user = new User(1, "User");

        try (Scanner scanner = new Scanner(System.in))
        {
            boolean running = true;
            while (running)
            {
                showMenu();
                int option = readInt(scanner, "Choose an option: ");

                try
                {
                    switch (option)
                    {
                        case 1:
                            int newId = readInt(scanner, "Note ID: ");
                            System.out.print("Title: ");
                            String title = scanner.nextLine();
                            System.out.print("Content: ");
                            String content = scanner.nextLine();
                            service.createNote(newId, title, content, user);
                            System.out.println("Note created.");
                            break;
                        case 2:
                            Notes note = service.viewNote(readInt(scanner, "Note ID: "));
                            if (note == null)
                            {
                                System.out.println("Note not found.");
                            }
                            else
                            {
                                printNote(note);
                            }
                            break;
                        case 3:
                            int updateId = readInt(scanner, "Note ID: ");
                            System.out.print("New title: ");
                            String newTitle = scanner.nextLine();
                            System.out.print("New content: ");
                            String newContent = scanner.nextLine();
                            service.updateNote(updateId, newTitle, newContent, user);
                            System.out.println("Note updated.");
                            break;
                        case 4:
                            service.deleteNote(readInt(scanner, "Note ID: "));
                            System.out.println("Note deleted.");
                            break;
                        case 5:
                            printNotes(service.viewAllNotes(user));
                            break;
                        case 6:
                            System.out.print("Search title/content: ");
                            printNotes(service.searchNotes(scanner.nextLine()));
                            break;
                        case 7:
                            int pinId = readInt(scanner, "Note ID: ");
                            System.out.print("Pin this note? (y/n): ");
                            boolean pinned = scanner.nextLine().trim().equalsIgnoreCase("y");
                            service.pinNote(pinId, pinned);
                            System.out.println(pinned ? "Note pinned." : "Note unpinned.");
                            break;
                        
                    }
                }
                catch (IllegalArgumentException ex)
                {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        }
    }

    private static void showMenu()
    {
        System.out.println("\n--- Note App ---");
        System.out.println("1. Create note");
        System.out.println("2. View note");
        System.out.println("3. Update note");
        System.out.println("4. Delete note");
        System.out.println("5. View all notes");
        System.out.println("6. Search notes");
        System.out.println("7. Pin / unpin note");
        System.out.println("8. Exit");
    }

    private static int readInt(Scanner scanner, String prompt)
    {
        while (true)
        {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try
            {
                return Integer.parseInt(input);
            }
            catch (NumberFormatException ex)
            {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void printNotes(List<Notes> notes)
    {
        if (notes.isEmpty())
        {
            System.out.println("No notes found.");
            return;
        }

        for (Notes note : notes)
        {
            printNote(note);
        }
    }

    private static void printNote(Notes note)
    {
        System.out.println(note.getNoteId() + ". " + note.getTitle()
                + " - " + note.getContent()
                + " [Pinned: " + note.isPinned() + "]");
    }
}
