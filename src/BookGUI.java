import contact.ContactEntry;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class BookGUI {
    enum MENU_STATE {
        mainMenu,
        contactList,
        contactEntry,
        manageContacts,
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

    ArrayList<ContactEntry> contactEntries = new ArrayList<>();
    MENU_STATE menuState;
    VA_STATE VAState;

    Scanner scanner = new Scanner(System.in);

    boolean firstTime = false;
    boolean powerOn = true;

    void printMenu() {
        switch (menuState) {
            case mainMenu -> {}
            case contactList -> {}
            case contactEntry -> {}
            case manageContacts -> {}
            case addContact -> {}
            case removeContact -> {}
            case editContact -> {}
            case exit -> {}
            case null, default -> {}
        }
    }

    void printVA() {
        switch (VAState) {
            case first_greeting -> {}
            case happy -> {}
            case bored -> {}
            case confused -> {}
            case surprised -> {}
            case smug -> {}
            case sad -> {}
            case null, default -> {}
        }
    }


    void decideMenu(String desiredMenu) {
        switch (desiredMenu) {
            case "mainMenu" -> {
                menuState = MENU_STATE.mainMenu;
            }
            case "contactList" -> {
                menuState = MENU_STATE.contactList;
            }
            case "contactEntry" -> {
                menuState = MENU_STATE.contactEntry;
            }
            case "manageContacts" -> {
                menuState = MENU_STATE.manageContacts;
            }
            case "addContact" -> {
                menuState = MENU_STATE.addContact;
            }
            case "removeContact" -> {
                menuState = MENU_STATE.removeContact;
            }
            case "editContact" -> {
                menuState = MENU_STATE.editContact;
            }
            case "exit" -> {
                menuState = MENU_STATE.exit;
            }
            default -> {

            }
        }
    }


    void decideVA(String desiredEmotion) {

    }

    void addressMenuLogic() {

    }

    void openingScreen() {
        if (firstTime) {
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
            IO.print("Loading. . . \t\t [|||||||||||||||||||||||||]\nNow we're talking!");
            scanner.nextLine();
        }
        IO.print("\033[H\033[2J");
        IO.print("""
                 __      __       .__                                  \s
                /  \\    /  \\ ____ |  |   ____  ____   _____   ____     \s
                \\   \\/\\/   // __ \\|  | _/ ___\\/  _ \\ /     \\_/ __ \\    \s
                 \\        /\\  ___/|  |_\\  \\__(  <_> )  Y Y  \\  ___/    \s
                  \\__/\\  /  \\___  >____/\\___  >____/|__|_|  /\\___  > /\\\s
                       \\/       \\/          \\/            \\/     \\/  \\/\s
                      __________    _____  _________  ____  __.        \s
                      \\______   \\  /  _  \\ \\_   ___ \\|    |/ _|        \s
                       |    |  _/ /  /_\\  \\/    \\  \\/|      <          \s
                       |    |   \\/    |    \\     \\___|    |  \\         \s
                       |______  /\\____|__  /\\______  /____|__ \\ /\\     \s
                              \\/         \\/        \\/        \\/ \\/     \s
                """
        );
        scanner.nextLine();
        IO.print("\033[H\033[2J");
        decideMenu("mainMenu");
    }

    void setupPremadeContacts() {
        ArrayList<Integer> usedNumbers = new ArrayList<>();

        for (int i = 0; i < 3;) {
            int random = ThreadLocalRandom.current().nextInt(0, 9);
            if (!usedNumbers.contains(random)) {
                usedNumbers.add(random);
                switch (random) {
                    case 0 -> contactEntries.add(new ContactEntry("Arneius Vandertart", "arneius@sw.ef", "0733821185", ContactEntry.EntryRelation.honored, false, ThreadLocalRandom.current().nextInt(50, 59)));

                    case 1 -> contactEntries.add(new ContactEntry("Janie Mentael", "janmen@mh.wl", "0733817153", ContactEntry.EntryRelation.hostile, true, ThreadLocalRandom.current().nextInt(61, 63)));

                    case 2 -> contactEntries.add(new ContactEntry("Therl Bleakrock", "bigdawg@og.dt", "0733817088", ContactEntry.EntryRelation.exalted, false, ThreadLocalRandom.current().nextInt(15, 19)));

                    case 3 -> contactEntries.add(new ContactEntry("Verin Stromair", "airstrom@sw.ef", "0270570056", ContactEntry.EntryRelation.unfriendly, true, ThreadLocalRandom.current().nextInt(43, 47)));

                    case 4 -> contactEntries.add(new ContactEntry("Maeri Copperstasche", "mystascheisamazing@if.dm", "0270565952", ContactEntry.EntryRelation.neutral, true, ThreadLocalRandom.current().nextInt(24, 28)));

                    case 5 -> contactEntries.add(new ContactEntry("Artis Londern", "londern.artis@ld.tg", "0270827529", ContactEntry.EntryRelation.neutral, false, ThreadLocalRandom.current().nextInt(32, 41)));

                    case 6 -> contactEntries.add(new ContactEntry("Sunji lifetrall", "chiefji@og.dt", "0270537217", ContactEntry.EntryRelation.friendly, false, ThreadLocalRandom.current().nextInt(3, 7)));

                    case 7 -> contactEntries.add(new ContactEntry("Stolas Da'bird", "bigbird@pr.hv", "0270569472", ContactEntry.EntryRelation.hostile, true, ThreadLocalRandom.current().nextInt(50, 59)));

                    case 8 -> contactEntries.add(new ContactEntry("Lunie Wolfenhart", "hellhound@pr.hv", "0270532617", ContactEntry.EntryRelation.honored, false, ThreadLocalRandom.current().nextInt(1, 2)));

                    case 9 -> contactEntries.add(new ContactEntry("Mildred Bucktooth", "southern_bounty@gr.hv", "0270832193", ContactEntry.EntryRelation.unfriendly, false, ThreadLocalRandom.current().nextInt(59, 61)));

                }
                i++;
            }
        }
    }

    void main() {
        openingScreen();
        setupPremadeContacts();
        IO.println(contactEntries);
        //while (powerOn) {}
    }

}
