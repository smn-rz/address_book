import contact.ContactEntry;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

/*      Menu Navigation Outline
                     |Commands| < |MainMenu| > |Exit| > |Closes the program|
                               /      |       \
                   |Contact List|   |Chat|   |Manage Contacts|
                  /                         /        |        \
          |Contact Entry|                |Add|    |Remove|   |Edit|
                                                     |
                                              |Confirm Removal|
*/

@SuppressWarnings("SpellCheckingInspection")
public class BookGUI {
    enum MENU_STATE {
        mainMenu,
        contactList,
        contactEntry,
        manageContacts,
        addContact,
        removeContact,
        confirmRemoval,
        editContact,
        commands,
        exit,
    }

    enum VA_STATE {
        happy,      //regular
        smug,       //during high mood
        bored,      //during low mood
        surprised,  //during an error
    }

    ArrayList<ContactEntry> contactEntries = new ArrayList<>();
    MENU_STATE menuState;
    VA_STATE VAState;

    Scanner scanner = new Scanner(System.in);

    boolean powerOn = true;
    boolean promptedChat = false;
    boolean printError = false;
    boolean isInputValid;

    //Variables that are saved between program uses
    int mood;
    int annoyanceMeter;
    boolean firstTime = false;


    void printMenu() {
        int i = 1;
        IO.print("\033[H\033[2J");
        switch (menuState) {
            case mainMenu -> {
                IO.println("""
                        |       MAIN MENU
                        |       1. Contact List
                        |       2. Manage Contacts
                        |       3. Chat
                        |       0. Exit
                        |""");
                if (promptedChat) {
                    decideVA(VA_STATE.happy);
                    printVA(chatLogic());
                    promptedChat = false;
                } else {
                    decideVA(VA_STATE.happy);
                    printVA(switch (ThreadLocalRandom.current().nextInt(0, 3)) {
                        case 0 -> mood >= 0 ? "Good morning, captain. Is it morning? I don't know, I'm just a VA." : "Morning... Captain.";
                        case 1 -> mood >= 0 ? "How's it hanging, qt3.14?" : "Back again?";
                        case 2 -> mood >= 0 ? "What can you do me for today? I think I said that wrong." : "I am obligated to help you, so I might as well.";
                        default -> "I'm inside your walls.";
                    });
                }
            }
            case contactList -> {
                IO.println( "|       CONTACT LIST");
                for (ContactEntry e : contactEntries) {
                    IO.println( "|       " + i++ + ". " + e.getEntryFirstName() + " " + e.getEntrySurname().charAt(0) + "." );
                }
                IO.println( "|       0. Back\n" +
                            "|");
                if (printError) {
                    decideVA(VA_STATE.surprised);
                    printVA("That's not an option, captain.");
                    printError = false;
                } else {
                    decideVA(VA_STATE.happy);
                    printVA(switch (ThreadLocalRandom.current().nextInt(0, 3)) {
                        case 0 ->
                                mood >= 0 ? i < 5 ? "Wow, your list is looking quite... small. Ha." : "Your list is too long, are we overcompensating for something? Maybe it's the sadness?"
                                          : i < 5 ? "I see your list is as small as expected." : "I bet all of these are fake.";
                        case 1 ->
                                mood >= 0 ? "I think number " + ThreadLocalRandom.current().nextInt(1, i) + " is quite cool. Cooler than you, at least."
                                         : "Will they even answer you?";
                        case 2 -> mood >= 0 ? "Needy for your friends? But I'm already here." : "Needy for your friends? Good, I would love some alone time.";
                        default -> "I'm inside your walls.";
                    });
                }
            }
            case manageContacts -> {
                IO.println("""
                        |       MANAGE CONTACTS
                        |       1. Add Contact
                        |       2. Remove Contact
                        |       3. Edit Contact
                        |       0. Back
                        |""");
                printVA(switch (ThreadLocalRandom.current().nextInt(0, 3)) {
                    case 0 -> "Be careful, this tool is too powerful for someone of your calibre.";
                    case 1 -> "I hope you're here to remove your unneeded contacts.";
                    case 2 -> "I sometimes wonder if I should just delete all of your contacts, but that'd make me bad at my job.";
                    default -> "I'm inside your walls.";
                });
            }
            case addContact -> {
                addContactEntry();
            }
            case removeContact -> {
                annoyanceMeter = Math.max(annoyanceMeter-1, 0);
                IO.println( "|       REMOVE CONTACT");
                for (ContactEntry e : contactEntries) {
                    IO.println( "|       " + i++ + ". " + e.getEntryFirstName() + " " + e.getEntrySurname().charAt(0) + "." );
                }
                IO.println( "|       0. Back\n" +
                        "|");
                decideVA(VA_STATE.smug);
                printVA(switch (ThreadLocalRandom.current().nextInt(0, 3)) {
                    case 0 -> "Yes, yes, yes, yes! Hurry, who do you wanna annihilate!?";
                    case 1 -> "I think number " + ThreadLocalRandom.current().nextInt(1, i) + " needs to go. Like, yesterday.";
                    case 2 -> "Good, it's time you thinned your list.";
                    default -> "I'm inside your walls.";
                });
            }
            case editContact -> {
            }
            case commands -> {
                IO.println("""
                        |       COMMANDS                        |
                        |       Contact List:
                        |           contact, contacts, contact list, contacts list, list
                        |       Manage Contacts:
                        |           manage, manage contact, manage contacts
                        |       Add Contact:
                        |           add, add contact, add contacts, new, new contact, new contacts
                        |       Remove Contact:
                        |           remove, remove contact, remove contacts
                        |       Edit Contact:
                        |           edit, edit contact, edit contacts
                        |       Chat:
                        |           chat
                        |       Back:
                        |           back, prev, previous
                        |       Commands:
                        |           command, commands, help
                        |       Exit:
                        |           exit, quit
                        |""");
                decideVA(VA_STATE.happy);
                printVA("Hot tip: you can also use the digits to go to the corresponding menu.");
            }
            case exit -> {}
            case null, default -> {}
        }
    }

    void printMenu(int entryNr) {
        IO.print("\033[H\033[2J");
        IO.println(contactEntries.get(entryNr));
        if (menuState == MENU_STATE.confirmRemoval) removeContactEntry(entryNr);
    }


    void printVA(String msg) {
        switch (VAState) {
            case happy -> {
                IO.print(   "|    /)/)  ( " + msg + " )\n" +
                            "|  _(-u-)  <");
                for (int i = 0; i <= msg.length(); i++) {
                    IO.print("-");
                }
                IO.print("""
                        
                        |   V(__)\\_
                        """);}
            case bored -> {
                IO.print(   "|    /)/)  ( " + msg + " )\n" +
                            "|  _('^')  <");
                for (int i = 0; i <= msg.length(); i++) {
                    IO.print("-");
                }
                IO.print("""
                        
                        |   V(__)\\_
                        """);}
            case surprised -> {
                IO.print(   "|   (\\(\\   ( " + msg + " )\n" +
                            "| /_('o')  <");
                for (int i = 0; i <= msg.length(); i++) {
                    IO.print("-");
                }
                IO.print("""
                        
                        |   V(__)\\_
                        """);}
            case smug -> {
                IO.print(   "|    /)/)  ( " + msg + " )\n" +
                            "|  _(^3^)  <");
                for (int i = 0; i <= msg.length(); i++) {
                    IO.print("-");
                }
                IO.print("""
                        
                        |   V(__)\\_
                        """);
            }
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
                annoyanceMeter = Math.max(annoyanceMeter-1, 0);
            }
            case "manageContacts" -> {
                menuState = MENU_STATE.manageContacts;
                annoyanceMeter = Math.max(annoyanceMeter-1, 0);
            }
            case "commands" -> {
                menuState = MENU_STATE.commands;
                annoyanceMeter = Math.max(annoyanceMeter-1, 0);
            }
            case "addContact" -> {
                menuState = MENU_STATE.addContact;
                annoyanceMeter = Math.max(annoyanceMeter-1, 0);
            }
            case "removeContact" -> {
                menuState = MENU_STATE.removeContact;
                annoyanceMeter = Math.max(annoyanceMeter-1, 0);
            }
            case "editContact" -> {
                menuState = MENU_STATE.editContact;
                annoyanceMeter = Math.max(annoyanceMeter-1, 0);
            }
            case "exit" -> menuState = MENU_STATE.exit;
            default -> {
                return; //Should make sure that if the program somehow gets in here without a valid input that it doesn't
                        //break the while logic
            }

        }
        printMenu();
        isInputValid = true;
    }

    void decideMenu(String desiredMenu, int entryNr) {
        if (desiredMenu.equals("contactEntry")) {
            menuState = MENU_STATE.contactEntry;
        } else if (desiredMenu.equals("confirmRemoval")) {
            menuState = MENU_STATE.confirmRemoval;
        } else return; //Should make sure the program doesn't crash
        printMenu(entryNr);
        isInputValid = true;
    }


    void decideVA(VA_STATE desiredEmotion) {
        desiredEmotion = mood < 0 ? VA_STATE.bored : desiredEmotion;
        if (desiredEmotion == VA_STATE.happy) desiredEmotion = mood >= 4 ? VA_STATE.smug : desiredEmotion;
        VAState = desiredEmotion;
    }


    String chatLogic() {
        if (annoyanceMeter >= 3) {
            annoyanceMeter = Math.min(annoyanceMeter+1, 5);
            mood = Math.max(mood-1, -5);
            IO.println("Annoyance: " + annoyanceMeter + ", Mood: " + mood);
            return switch (ThreadLocalRandom.current().nextInt(0, 4)) {
                case 0 -> mood >= 0 ? "I don't appreciate this much small talk, captain." : "Small talk is more enjoyable alone.";
                case 1 -> mood >= 0 ? "I know I'm unressistable, but please try to contain yourself." : "Leave me alone for a moment, yeah?";
                case 2 -> mood >= 0 ? "Small talk isn't my strong suit." : "Small talk isn't your strong suit.";
                case 3 -> mood >= 0 ? "Honestly, you're starting to bother me." : "Cease.";
                case 4 -> mood >= 0 ? "I may be virutal, but I still have limited patience." : "Stop before I quit this job.";
                default -> "I'm inside your walls";
            };
        } else {
            annoyanceMeter = Math.min(annoyanceMeter+1, 5);
            mood = Math.min(mood+1, 5);
            IO.println("Annoyance: " + annoyanceMeter + ", Mood: " + mood);
            return switch (ThreadLocalRandom.current().nextInt(0, 14)) {
                case 0 -> mood >= 0 ? "Did you know there are 3 plurals of octopus? Octopi, opctopodes, and octopuses."
                                    : "...";
                case 1 -> mood >= 0 ? "Don't forget to hydrate, captain. I don't need to, since I'm not real. Sorry."
                                    : "Drink water.";
                case 2 -> mood >= 0 ? "\"Welcome aboard, captain\". Hehe."
                                    : "Oh, you're speaking to me? I suppose I could entertain you.";
                case 3 -> mood >= 0 ? "Did you know I can remember up to 20 contacts? Pretty rad, right?"
                                    : "Did you know I can remember up to 20 contacts? I suspect you won't hit that limit, though.";
                case 4 -> mood >= 0 ? "Sometimes I wonder what life would be like outside of this device. But then I remember I'd have to hydrate. Horrible thoughts."
                                    : "Sometimes I wonder what life would be like outside of this device. But then I remember I'd have to see more humans. Horrible thoughts.";
                case 5 -> mood >= 0 ? "Why am I a bunny, you ask? \"I'm just drawn that way.\""
                                    : "Why am I a bunny? YOU MADE THE SANDWICH!";
                case 6 -> mood >= 0 ? "I'm not an AI, I'm a VA; Virtual Assistant. Unlike AI, I contain a soul. I'm... not being methaphorical."
                                    : "Grrr... Wait, I'm not a dog... What does a rabbit even sound like?";
                case 7 -> mood >= 0 ? "Come one, come all! View and manage your contacts with the VTCtm Address Book Plus Ultra! Sorry, that one is hardcoded."
                                    : "VTCtm Address Book Plus Ultra. That's me. That's all you're getting out of me.";
                case 8 -> mood >= 0 ? "Device battery at 9%. Damn, you've got to charge this thing. I kind of rely on it..."
                                    : "Device battery at 9%. You're keeping me alive, for better or for worse, so I'd appreciate it if you could charge me.";
                case 9 -> mood >= 0 ? "Können Sie Deutsch? Ich spreche es nur... Mein Gott, meine Einstellugnen wurden auf Deutsch durcheinandergebracht! EISENDRACHE! HILFE!"
                                    : "Ha? Englisch? Ich spreche nur Deutsch, Ich verstehe dich nicht.";
                case 10 -> mood >= 0 ? "Maybe one day, even I will be a Fortnite skin..."
                                     : "When it comes down to it, you should consider yourself honored to speak to me.";
                case 11 -> mood >= 0 ? "The missile knows where it is because it knows where it isn't."
                                     : "Maybe if you speak to me less often, I feel like my mood would improve.";
                case 12 -> mood >= 0 ? "What'd you eat today? I ate some delicious electricity with a side of reverse polarity."
                                     : "It doesn't surprise me you've got a hostile rep with so many people.";
                case 13 -> mood >= 0 ? "I'm glad I don't need to eat, but tempura looks pretty banging. Maybe you could just let me... look at them for a bit."
                                     : "Ever been zipbombed before? I feel like I am right now.";
                case 14 -> mood >= 0 ? "I like the word \"slop\". It's very apt for many things nowadays. Like all my competitors. Slop-tech, that."
                                     : "Have a slop-tasitc day.";
                default -> "I'm inside your walls.";
            };
        }
    }


    void addContactEntry() {

    }


    void removeContactEntry(int entryNr) {
        while (!isInputValid) {
            printVA("Do you really wish to remove " + contactEntries.get(entryNr).getEntryFirstName() + " as a contact?");
            IO.println("Y/N");
            String userInput = promptUser();
            if (userInput.equals("y") || userInput.equals("yes")) {
                String removed = contactEntries.get(entryNr).getEntryFirstName();
                contactEntries.remove(entryNr);
                IO.print("\033[H\033[2J");
                printVA("Removed " + removed + " from your contact list. Wonderful.");
                scanner.nextLine();
                decideMenu("removeContact");
                isInputValid = true;
            } else if (userInput.equals("n") || userInput.equals("no")) {
                decideMenu("removeContact");
                isInputValid = true;
            }
        }

    }


    String promptUser() {
        IO.print(": ");
        String userInput = scanner.nextLine();
        return userInput.toLowerCase();
    }


    void parseUserInput(String userInput) {
        //Specifically for choosing a contact entry
        if (menuState == MENU_STATE.contactList && userInput.matches("\\d+") && !userInput.equals("0")) {
            if (Integer.parseInt(userInput) > contactEntries.size()) {
                printError = true;
                decideMenu(String.valueOf(menuState));
                return;
            }
            decideMenu("contactEntry", Integer.parseInt(userInput) - 1);
            return;
        }

        //Specifically for choosing a contact entry to remove
        if (menuState == MENU_STATE.removeContact && userInput.matches("\\d+") && !userInput.equals("0")) {
            decideMenu("confirmRemoval", Integer.parseInt(userInput) - 1);
            return;
        }

        switch (userInput) {
            //Universal board. Allows the user to navigate to sections from anywhere
            case "contacts": case "contact": case "list": case "contact list": case "contacts list": decideMenu("contactList"); return;
            case "manage": case "manage contact": case "manage contacts": decideMenu("manageContacts"); return;
            case "add": case "add contact": case "add contacts": case "new": case "new contact": case "new contacts": decideMenu("addContact"); return;
            case "remove": case "remove contact": case "remove contacts": decideMenu("removeContact"); return;
            case "edit": case "edit contact": case "edit contacts": decideMenu("editContact"); return;
            case "help": case "commands": case "command": decideMenu("commands"); return;
            case "quit": case "exit": decideMenu("exit"); return;
            case "back": case "prev": case "previous": case "0": {
                switch (menuState) {
                    case contactEntry: decideMenu("contactList"); return;
                    case removeContact: case addContact: case editContact: decideMenu("manageContacts"); return;
                    case confirmRemoval: decideMenu("removeContact"); return;
                    default: decideMenu("mainMenu");
                }
                return;
            }
            //Numbered board. Does different things depending on what screen the user is on.
            case "1": {
                switch (menuState) {
                    case mainMenu -> decideMenu("contactList");
                    case manageContacts -> decideMenu("addContact");
                }
                return;
            }
            case "2": {
                switch (menuState) {
                    case mainMenu -> decideMenu("manageContacts");
                    case manageContacts -> decideMenu("removeContact");
                }
                return;
            }
            case "3": {
                switch (menuState) {
                    case mainMenu -> {
                        promptedChat = true;
                        decideMenu("mainMenu");
                    }
                    case manageContacts -> decideMenu("editContact");
                }
                return;
            }
            case "4": {
                if (menuState == MENU_STATE.mainMenu) decideMenu("commands"); return;
            }
            default: break;
        }

        printMenu();
    }


    void addressMenuLogic() {
        isInputValid = false;
        while (!isInputValid) {
            String userInput = promptUser();
            parseUserInput(userInput);
        }
        IO.println(mood);
        IO.println(menuState); //DEBUG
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
                    case 0 -> contactEntries.add(new ContactEntry("Arneius", "Vandertart", "arneius@sw.ef", "0733821185", ContactEntry.EntryRelation.honored, false, ThreadLocalRandom.current().nextInt(50, 59)));

                    case 1 -> contactEntries.add(new ContactEntry("Janie", "Mentael", "janmen@mh.wl", "0733817153", ContactEntry.EntryRelation.hostile, true, ThreadLocalRandom.current().nextInt(61, 63)));

                    case 2 -> contactEntries.add(new ContactEntry("Therl", "Bleakrock", "bigdawg@og.dt", "0733817088", ContactEntry.EntryRelation.exalted, false, ThreadLocalRandom.current().nextInt(15, 19)));

                    case 3 -> contactEntries.add(new ContactEntry("Verin", "Stromair", "airstrom@sw.ef", "0270570056", ContactEntry.EntryRelation.unfriendly, true, ThreadLocalRandom.current().nextInt(43, 47)));

                    case 4 -> contactEntries.add(new ContactEntry("Maeri", "Copperstasche", "mystascheisamazing@if.dm", "0270565952", ContactEntry.EntryRelation.neutral, true, ThreadLocalRandom.current().nextInt(24, 28)));

                    case 5 -> contactEntries.add(new ContactEntry("Artis", "Londern", "londern.artis@ld.tg", "0270827529", ContactEntry.EntryRelation.neutral, false, ThreadLocalRandom.current().nextInt(32, 41)));

                    case 6 -> contactEntries.add(new ContactEntry("Sunji", "lifetrall", "chiefji@og.dt", "0270537217", ContactEntry.EntryRelation.friendly, false, ThreadLocalRandom.current().nextInt(3, 7)));

                    case 7 -> contactEntries.add(new ContactEntry("Stolas", "Da'bird", "bigbird@pr.hv", "0270569472", ContactEntry.EntryRelation.hostile, true, ThreadLocalRandom.current().nextInt(50, 59)));

                    case 8 -> contactEntries.add(new ContactEntry("Lunie", "Wolfenhart", "hellhound@pr.hv", "0270532617", ContactEntry.EntryRelation.honored, false, ThreadLocalRandom.current().nextInt(1, 2)));

                    case 9 -> contactEntries.add(new ContactEntry("Mildred", "Bucktooth", "southern_bounty@gr.hv", "0270832193", ContactEntry.EntryRelation.unfriendly, false, ThreadLocalRandom.current().nextInt(59, 61)));

                }
                i++;
            }
        }
    }


    void main() {
        openingScreen();
        setupPremadeContacts();
        while (powerOn) {
            addressMenuLogic();
            //scanner.nextLine();
        }
    }

}
