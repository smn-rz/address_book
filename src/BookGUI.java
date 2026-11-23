import contact.ContactEntry;
import java.util.Scanner;

public class BookGUI {
    enum BOOK_STATE {
        menu,
        contactList,
        contact,
        addContact,
        removeContact,
        editContact,
        exit,
        none
    }

    enum VA_STATE {
        first_greeting,
        happy,
        bored,
        confused,
        surprised,
        smug,
        sad,
        none
    }

    Scanner scanner = new Scanner(System.in);


    void printBook() {

    }


    void opening_screen() {
        IO.print("Loading. . . \t\t [-------------------------]\n\"Press any button to load the program. . .\"");
        scanner.nextLine();
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [|||||--------------------]\n\"Press any button to continue loading the program. . .\"");
        scanner.nextLine();
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [||||||||||||-------------]\n\"Hmm. . . It's usually done by now.\"");
        scanner.nextLine();
        IO.print("\033[H\033[2J");
        IO.print(
                """
                        "Loading. . .
                        _______________________
                        | /////////////////// |
                        | -- |¨¨¨¨¨¨¨¨¨¨¨| // |
                        | -- |           | // |
                        | -- |           | // |
                        | -- |___________| // |
                        | -----------//////// |
                        ¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨
                        "What the aitch happened here?"
                """
                );
        scanner.nextLine();
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [||||||||||||||||||||-----]\n");
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [|||||||||||||||||||||----]\n");
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [||||||||||||||||||||||---]\n");
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [|||||||||||||||||||||||--]\n");
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [||||||||||||||||||||||||-]\n");
        IO.print("\033[H\033[2J");
        IO.print("Loading. . . \t\t [|||||||||||||||||||||||||]\n");
    }


    public void main() {
        opening_screen();
        scanner.nextLine();

    }

}
