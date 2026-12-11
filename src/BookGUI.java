import contact.ContactEntry;
import contact.ContactEntry.EntryRelation;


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
        whatToEdit,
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

    int mood;
    int annoyanceMeter;

    void clearScreen() {
        IO.print("\033[H\033[2J");
    }


    void printMenu() {
        int i = 1;
        clearScreen();
        switch (menuState) {
            case mainMenu -> {
                IO.println("""
                        |       MAIN MENU
                        |       1. Contact List
                        |       2. Manage Contacts
                        |       3. Chat
                        |       4. Commands
                        |       0. Exit
                        |""");
                if (promptedChat) {
                    decideVA(VA_STATE.happy);
                    printVA(chatDialogue());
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
                decideVA(VA_STATE.happy);
                printVA(switch (ThreadLocalRandom.current().nextInt(0, 3)) {
                    case 0 -> "Be careful, this tool is too powerful for someone of your calibre.";
                    case 1 -> "I hope you're here to remove your unneeded contacts.";
                    case 2 -> "I sometimes wonder if I should just delete all of your contacts, but that'd make me bad at my job.";
                    default -> "I'm inside your walls.";
                });
            }
            case addContact -> {
                if (contactEntries.size() >= 20) {
                    IO.println("""
                            |       ADD CONTACT
                            |       0. Back
                            |""");
                    decideVA(VA_STATE.smug);
                    printVA("You've reached the max number of contacts... when did you get so popular?");
                } else {
                    IO.println("""
                            |       ADD CONTACT
                            |       1. Add new contact
                            |       0. Back
                            |""");
                    decideVA(VA_STATE.smug);
                    printVA("Do you really wish to add a new contact? Like... really really?");
                }
            }
            case removeContact -> {
                IO.println( "|       REMOVE CONTACT");
                for (ContactEntry e : contactEntries) {
                    IO.println( "|       " + i++ + ". " + e.getEntryFirstName() + " " + e.getEntrySurname().charAt(0) + "." );
                }
                IO.println( "|       0. Back\n" +
                        "|");
                decideVA(VA_STATE.smug);
                if (printError) {
                    decideVA(VA_STATE.surprised);
                    printVA("That's not an option, captain.");
                    printError = false;
                } else {
                    printVA(switch (ThreadLocalRandom.current().nextInt(0, 3)) {
                        case 0 -> "Yes, yes, yes, yes! Hurry, who do you wanna annihilate!?";
                        case 1 ->
                                "I think number " + ThreadLocalRandom.current().nextInt(1, i) + " needs to go. Like, yesterday.";
                        case 2 -> "Good, it's time you thinned your list.";
                        default -> "I'm inside your walls.";
                    });
                }
            }
            case editContact -> {
                IO.println( "|       EDIT CONTACT");
                for (ContactEntry e : contactEntries) {
                    IO.println( "|       " + i++ + ". " + e.getEntryFirstName() + " " + e.getEntrySurname().charAt(0) + "." );
                }
                IO.println( "|       0. Back\n" +
                        "|");
                decideVA(VA_STATE.happy);
                if (printError) {
                    decideVA(VA_STATE.surprised);
                    printVA("That's not an option, captain.");
                    printError = false;
                } else {
                    printVA("which one would you like to edit?");
                }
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
            case exit -> {
                decideVA(VA_STATE.happy);
                printVA("Goodbye, captain. See you later.");
                scanner.nextLine();
                powerOn = false;
            }
            case null, default -> {}
        }
    }

    void printMenu(int entryNr) {
        clearScreen();
        if (menuState == MENU_STATE.contactEntry) {
                IO.println(contactEntries.get(entryNr));
                scanner.nextLine();
                decideMenu("contactList");
        }
        if (menuState == MENU_STATE.confirmRemoval) {
            IO.println(contactEntries.get(entryNr));

            removeContactEntry(entryNr);
        }
        if (menuState == MENU_STATE.whatToEdit) {
            IO.println(contactEntries.get(entryNr));
            IO.println("""
                        |       WHAT TO EDIT
                        |       1. First Name
                        |       2. Surname
                        |       3. Email
                        |       4. Phone Number
                        |       5. Relation
                        |       6. At War
                        |       7. Level
                        |       0. Back
                        |""");
            decideVA(VA_STATE.happy);
            printVA("What do you wish to edit?");
            editContactEntry(entryNr);
        }
    } //Overloading for displaying contact entries.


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
            case "mainMenu" -> menuState = MENU_STATE.mainMenu;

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
        switch (desiredMenu) {
            case "contactEntry" -> menuState = MENU_STATE.contactEntry;
            case "confirmRemoval" -> menuState = MENU_STATE.confirmRemoval;
            case "whatToEdit" -> menuState = MENU_STATE.whatToEdit;
            default -> {
                return; //Should make sure the program doesn't crash
            }
        }
        printMenu(entryNr);
        isInputValid = true;
    } //Overloading for displaying contact entries.


    void decideVA(VA_STATE desiredEmotion) {
        desiredEmotion = mood < 0 ? VA_STATE.bored : desiredEmotion;
        if (desiredEmotion == VA_STATE.happy) desiredEmotion = mood >= 4 ? VA_STATE.smug : desiredEmotion;
        VAState = desiredEmotion;
    }


    String chatDialogue() {
        if (annoyanceMeter >= 3) {
            annoyanceMeter = Math.min(annoyanceMeter+1, 5);
            mood = Math.max(mood-1, -5);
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
        String firstName;
        String surname;
        while (true) {
            firstName = decideNewContactName(false, "Let's start with their first name.");
            surname = decideNewContactName(true, "Now their surname");

            if (checkForDuplicateName(firstName, surname)) {
                clearScreen();
                printVA("That name already exists, try again.");
                scanner.nextLine();
            } else {
                break;
            }
        }
        String email = decideNewContactEmail("Next up, their E-mail address.");
        String phone = decideNewContactPhone("Now, their phone number, between 9 and 12 digits.");
        EntryRelation currentRelation = decideNewContactRelation("What is your current relation with this individual? You can choose between; Exalted, Honored, Friendly, Neutral, Unfriendly, and Hostile.");
        boolean atWar;
        if (currentRelation == EntryRelation.exalted || currentRelation == EntryRelation.honored) {
            atWar = false;
        } else if (currentRelation == EntryRelation.hostile) {
            atWar = true;
        } else atWar = decideNewContactAtWar();
        int level = decideNewContactLvl();

        clearScreen();
        decideVA(VA_STATE.bored);
        String contactPreview = "| " + firstName + " " + surname + "\tLvl: " + level +
                                "\n|      E-mail:\n|      \t\t" + email +
                                "\n|      Phone Number:\n|      \t\t" + phone +
                                "\n|      Reputation:\n|      \t\t" + currentRelation +
                                "\n|      \t\t" + (atWar ? "At war" : "Not at war");
        IO.println(contactPreview);
        printVA("Alright, is this info correct? Y/N?");
        decideCreateContact: while (true) {
            String userInput = parseYesNo(promptUser());
            switch (userInput) {
                case "yes" -> {
                    contactEntries.add(new ContactEntry(firstName, surname, email, phone, currentRelation, atWar, level));
                    clearScreen();
                    decideVA(VA_STATE.bored);
                    IO.println(contactPreview);
                    printVA("Yeah, alright. Contact added.");
                    scanner.nextLine();
                    break decideCreateContact;
                }
                case "no" -> {
                    clearScreen();
                    decideVA(VA_STATE.smug);
                    IO.println(contactPreview);
                    printVA("You're right, let's scrap it all!");
                    scanner.nextLine();
                    break decideCreateContact;
                }
                case null, default -> {
                    clearScreen();
                    decideVA(VA_STATE.surprised);
                    IO.println(contactPreview);
                    printVA("It's a yes or no question, captain.");
                }
            }
        }
        decideMenu("mainMenu");
    }


    boolean checkForDuplicateName(String firstName, String surame) {
        for (ContactEntry e : contactEntries) {
            if (e.getEntryFirstName().equalsIgnoreCase(firstName) && e.getEntrySurname().equalsIgnoreCase(surame)) {
                return true;
            }
        }
        return false;
    }
    boolean checkForDuplicateEmail(String email) {
        for (ContactEntry e : contactEntries) {
            if (e.getEntryEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
    boolean checkForDuplicatePhone(String phonenr) {
        for (ContactEntry e : contactEntries) {
            if (e.getEntryPhone().equalsIgnoreCase(phonenr)) {
                return true;
            }
        }
        return false;
    }


    String decideNewContactName(boolean inputSurname, String msg) {
        clearScreen();
        decideVA(VA_STATE.bored);
        printVA(msg);
        while (true) {
            try {
                String name = promptUserNewContactName(!inputSurname ? "First Name: " : "Surname: ");
                if (ContactEntry.isNameValid(name)) {
                    return name;
                }
                clearScreen();
                decideVA(VA_STATE.surprised);
                String invalidReason = ContactEntry.whyIsNameInvalid(name);
                printVA(switch (invalidReason) {
                    case "containsDigits" -> "Name cannot contain digits, please try again.";
                    case "unknownCharacter" -> "Name can only contain A-Z, latin script. Please try again.";
                    default -> "Names can only be A-Z -- latin script -- no digits, and cannot be empty. Please try again.";
                });
            } catch (StringIndexOutOfBoundsException e) {
                clearScreen();
                decideVA(VA_STATE.surprised);
                printVA("Name cannot be empty, please try again.");
            }
        }
    }
    String decideNewContactEmail(String msg) {
        clearScreen();
        decideVA(VA_STATE.bored);
        printVA(msg);
        while (true) {
            try {
                String email = promptUserNewContactEmail();
                if (checkForDuplicateEmail(email)) {
                    clearScreen();
                    printVA("That e-mail already exists, try again.");
                } else if (ContactEntry.isEmailValid(email)) {
                    return email;
                } else {
                    clearScreen();
                    decideVA(VA_STATE.surprised);
                    String invalidReason = ContactEntry.whyIsEmailInvalid(email);
                    printVA(switch (invalidReason) {
                        case "empty" -> "E-mail cannot be empty, please try again.";
                        case "unknownCharacter" ->
                                "E-mail address can only contain A-Z -- latin script-- and digits (Though not after the dot(.)), please try again";
                        case "noUsername" -> "You need a username for the e-mail address, please try again.";
                        case "noAtSign" -> "You need to include an @ sign in the e-mail address, please try again.";
                        case "invalidDomainName" ->
                                "Please remember to include both the @ sign and the dot(.) alongside the characters inbetween and after.";
                        default -> "Here's an example e-mail: you@example.com";
                    });
                }
            } catch (StringIndexOutOfBoundsException e) {
                clearScreen();
                decideVA(VA_STATE.surprised);
                printVA("E-mail cannot be empty, please try again.");
            }
        }
    }
    String decideNewContactPhone(String msg) {
        clearScreen();
        decideVA(VA_STATE.bored);
        printVA(msg);
        while (true) {
            try {
                String phone = promptUserNewContactPhone();
                if (checkForDuplicatePhone(phone)) {
                    clearScreen();
                    printVA("That number already exists, try again.");
                } else if (ContactEntry.isPhoneValid(phone)) {
                    return phone;
                } else {
                    clearScreen();
                    decideVA(VA_STATE.surprised);
                    String invalidReason = ContactEntry.whyIsPhoneInvalid(phone);
                    printVA(switch (invalidReason) {
                        case "empty" -> "Phone number cannot be empty, please try again.";
                        case "notJustDigits" -> "Phone numbers can only contain between 9 to 12 digits, please try again.";
                        case "tooShort" -> "Phone number is too short, it has to be at least 9 digits long";
                        case "tooLong" -> "Phone number is too long, it has to be at most 12 digits long";
                        default -> "Here's an example phone number: 0714567893";
                    });
                }
            } catch (StringIndexOutOfBoundsException e) {
                clearScreen();
                decideVA(VA_STATE.surprised);
                printVA("Phone number cannot be empty, please try again.");
            }
        }
    }
    EntryRelation decideNewContactRelation(String msg) {
        clearScreen();
        decideVA(VA_STATE.bored);
        printVA(msg);
        while (true) {
            try {
                String relation = promptUserNewContactRealtion();
                if (ContactEntry.isRelationValid(relation)) {
                    return switch (relation) {
                        case "exalted" -> EntryRelation.exalted;
                        case "honored" -> EntryRelation.honored;
                        case "friendly" -> EntryRelation.friendly;
                        case "unfriendly" -> EntryRelation.unfriendly;
                        case "hostile" -> EntryRelation.hostile;
                        default -> EntryRelation.neutral;
                    };
                } else {
                    clearScreen();
                    decideVA(VA_STATE.surprised);
                    String invalidReason = ContactEntry.whyIsRelationInvalid(relation);
                    printVA(invalidReason.equalsIgnoreCase("empty") ?
                        "You must enter a relation level, please try again. You can choose between; Exalted, Honored, Friendly, Neutral, Unfriendly, and Hostile."
                        : "That relation level doesn't exist. You can choose between; Exalted, Honored, Friendly, Neutral, Unfriendly, and Hostile."
                    );
                }
            } catch (StringIndexOutOfBoundsException e) {
                clearScreen();
                decideVA(VA_STATE.surprised);
                printVA("Relation cannot be empty, please try again. You can choose between; Exalted, Honored, Friendly, Neutral, Unfriendly, and Hostile.");
            }
        }
    }
    boolean decideNewContactAtWar() {
        clearScreen();
        decideVA(VA_STATE.bored);
        printVA("Now then, are you at war with this individual?");
        while (true) {
            try {
                String atWar = promptUserNewContactAtWar();
                switch (atWar) {
                    case "yes" -> {
                        return true;
                    }
                    case "no" -> {
                        return false;
                    }
                    case null, default -> {
                        clearScreen();
                        decideVA(VA_STATE.surprised);
                        printVA("It's a yes or no question, captain.");
                    }
                }
            } catch (StringIndexOutOfBoundsException e) {
                clearScreen();
                decideVA(VA_STATE.surprised);
                printVA("Yes or no, input cannot be empty.");
            }
        }
    }
    int decideNewContactLvl() {
        clearScreen();
        decideVA(VA_STATE.bored);
        printVA("Lastly, what level is this individual? Between 1 and 60.");
        while (true) {
            try {
                String lvl = promptUserNewContactLvl();
                if (ContactEntry.isLevelValid(lvl)) {
                    return Integer.parseInt(lvl);
                } else {
                    clearScreen();
                    decideVA(VA_STATE.surprised);
                    String invalidReason = ContactEntry.whyIsLevelInvalid(lvl);
                    printVA(switch (invalidReason) {
                        case "empty" -> "Level cannot be empty, please try again.";
                        case "notJustDigits" -> "Levels can only be digits, please try again.";
                        case "outsideRange" -> "Levels can only be between 1 and 60.";
                        default -> "Here's an example level: " + ThreadLocalRandom.current().nextInt(1, 60);
                    });
                }

            } catch (StringIndexOutOfBoundsException e) {
                clearScreen();
                decideVA(VA_STATE.surprised);
                printVA("Level cannot be empty.");
            }
        }
    }


    void removeContactEntry(int entryNr) {
        decideVA(VA_STATE.smug);
        printVA("Do you really wish to remove " + contactEntries.get(entryNr).getEntryFirstName() + " as a contact?");
        while (true) {
            IO.println("Y/N");
            String userInput = promptUser();
            String parsedInput = parseYesNo(userInput);
            if (parsedInput == null) {
                clearScreen();
                IO.println(contactEntries.get(entryNr));
                decideVA(VA_STATE.surprised);
                printVA("It's a yes or no question, captain.");
            } else if (parsedInput.equals("yes")) {
                String removed = contactEntries.get(entryNr).getEntryFirstName();
                contactEntries.remove(entryNr);
                clearScreen();
                printVA("Removed " + removed + " from your contact list. Wonderful.");
                scanner.nextLine();
                decideMenu("removeContact");
                break;
            } else if (parsedInput.equals("no")) {
                decideMenu("removeContact");
                break;
            }
        }
    }


    void editContactAtWar(ContactEntry currentEntry) {
        while (true) {
            try {
                String atWar = promptUserNewContactAtWar();
                if (atWar != null && (atWar.equals("yes") || atWar.equals("no"))) {
                    currentEntry.setAtWar(atWar.equalsIgnoreCase("yes") != currentEntry.isAtWar());
                    break;
                }
                clearScreen();
                decideVA(VA_STATE.happy);
                printVA(currentEntry.isAtWar() ? "Do you wish to make peace with " + currentEntry.getEntryFirstName() + "?"
                                                : "Do you wish to go to war with " + currentEntry.getEntryFirstName() + "?");

            } catch (StringIndexOutOfBoundsException e) {
                clearScreen();
                decideVA(VA_STATE.happy);
                printVA(currentEntry.isAtWar() ? "Do you wish to make peace with " + currentEntry.getEntryFirstName() + "?"
                                                : "Do you wish to go to war with " + currentEntry.getEntryFirstName() + "?");
            }
        }
    }

    void editContactEntry(int entryNr) {
        ContactEntry currentEntry = contactEntries.get(entryNr);
        editContactScanner: while (true) {
            String desiredChange = promptUser();
            switch (parseUserInputEditContact(desiredChange)) {
                case "firstName" -> {
                    String name = decideNewContactName(false, "Please enter a new first name for this contact.");
                    currentEntry.setEntryFirstName(name);
                    decideMenu("whatToEdit", entryNr);
                    break editContactScanner;
                }
                case "surname" -> {
                    String name = decideNewContactName(true, "Please enter a new surname for this contact.");
                    currentEntry.setEntrySurname(name);
                    decideMenu("whatToEdit", entryNr);
                    break editContactScanner;
                }
                case "email" -> {
                    String email = decideNewContactEmail("Please enter a new e-mail for this contact.");
                    currentEntry.setEntryEmail(email);
                    decideMenu("whatToEdit", entryNr);
                    break editContactScanner;
                }
                case "phonenr" -> {
                    String phone = decideNewContactPhone("Please enter a new phone number for this contact between 9 to 12 digits.");
                    currentEntry.setEntryPhone(phone);
                    decideMenu("whatToEdit", entryNr);
                    break editContactScanner;
                }
                case "relation" -> {
                    EntryRelation relation = decideNewContactRelation("What's your new relation with " + currentEntry.getEntryFirstName() + "? Remember, you can choose between; Exalted, Honored, Friendly, Neutral, Unfriendly, and Hostile.");
                    currentEntry.setEntryCurrentRelation(relation);
                    if (currentEntry.getEntryCurrentRelation().equalsIgnoreCase("exalted") || currentEntry.getEntryCurrentRelation().equalsIgnoreCase("honored")) {
                        currentEntry.setAtWar(false);
                    } else if (currentEntry.getEntryCurrentRelation().equalsIgnoreCase("hostile")) {
                        currentEntry.setAtWar(true);
                    }
                    decideMenu("whatToEdit", entryNr);
                    break editContactScanner;
                }
                case "atWar" -> {
                    if (currentEntry.getEntryCurrentRelation().equalsIgnoreCase("exalted") || contactEntries.get(entryNr).getEntryCurrentRelation().equalsIgnoreCase("honored")) {
                        clearScreen();
                        IO.println(contactEntries.get(entryNr));
                        IO.println("""
                        |       WHAT TO EDIT
                        |       1. First Name
                        |       2. Surname
                        |       3. Email
                        |       4. Phone Number
                        |       5. Relation
                        |       6. At War
                        |       7. Level
                        |       0. Back
                        |""");
                        decideVA(VA_STATE.happy);
                        printVA("You cannot go to war with someone you're honored or exalted with.");
                    } else if (currentEntry.getEntryCurrentRelation().equalsIgnoreCase("hostile")) {
                        clearScreen();
                        IO.println(contactEntries.get(entryNr));
                        IO.println("""
                        |       WHAT TO EDIT
                        |       1. First Name
                        |       2. Surname
                        |       3. Email
                        |       4. Phone Number
                        |       5. Relation
                        |       6. At War
                        |       7. Level
                        |       0. Back
                        |""");
                        decideVA(VA_STATE.happy);
                        printVA("You cannot be at peace with someone you're hostile with.");
                    } else {
                        clearScreen();
                        decideVA(VA_STATE.happy);
                        printVA(currentEntry.isAtWar() ? "Do you wish to make peace with " + currentEntry.getEntryFirstName() + "?"
                                                    : "Do you wish to go to war with " + currentEntry.getEntryFirstName() + "?");
                        editContactAtWar(currentEntry);
                        decideMenu("whatToEdit", entryNr);
                        break editContactScanner;
                    }
                }
                case "lvl" -> {
                    clearScreen();
                    IO.println(contactEntries.get(entryNr));
                    IO.println("""
                        |       WHAT TO EDIT
                        |       1. First Name
                        |       2. Surname
                        |       3. Email
                        |       4. Phone Number
                        |       5. Relation
                        |       6. At War
                        |       7. Level
                        |       0. Back
                        |""");
                    decideVA(VA_STATE.happy);
                    printVA("You cannot change someone's level, that's for them to grind.");
                }
                case "back" -> {
                    decideMenu("editContact");
                    break editContactScanner;
                }
                case "none" -> {
                    clearScreen();
                    IO.println(contactEntries.get(entryNr));
                        IO.println("""
                        |       WHAT TO EDIT
                        |       1. First Name
                        |       2. Surname
                        |       3. Email
                        |       4. Phone Number
                        |       5. Relation
                        |       6. At War
                        |       7. Level
                        |       0. Back
                        |""");
                        decideVA(VA_STATE.happy);
                        printVA("That isn't an option, what would you like to edit?");
                }
            }
        }
    }


    String parseYesNo(String userInput) {
        if (userInput.equalsIgnoreCase("y") || userInput.equalsIgnoreCase("yes")) return "yes";
        if (userInput.equalsIgnoreCase("n") || userInput.equalsIgnoreCase("no")) return "no";
        return null;
    }


    String promptUser() {
        IO.print(": ");
        String userInput = scanner.nextLine();
        return userInput.toLowerCase();
    }

    String promptUserNewContactName(String msg) {
        IO.print(msg);
        String userInput = scanner.nextLine();
        return (userInput.substring(0, 1).toUpperCase() + userInput.substring(1).toLowerCase()).trim();
    }
    String promptUserNewContactEmail() {
        IO.print("Email: ");
        String userInput = scanner.nextLine();
        return userInput.trim().toLowerCase();
    }
    String promptUserNewContactPhone() {
        IO.print("Phone: ");
        String userInput = scanner.nextLine();
        return userInput.trim();
    }
    String promptUserNewContactRealtion() {
        IO.print("Current Relation: ");
        String userInput = scanner.nextLine();
        return userInput.trim().toLowerCase();
    }
    String promptUserNewContactAtWar() {
        IO.print("Y/N: ");
        String userInput = scanner.nextLine();
        return parseYesNo(userInput.trim());
    }
    String promptUserNewContactLvl() {
        IO.print("Level: ");
        String userInput = scanner.nextLine();
        return userInput.trim();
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
            if (Integer.parseInt(userInput) > contactEntries.size()) {
                printError = true;
                decideMenu(String.valueOf(menuState));
                return;
            }
            decideMenu("confirmRemoval", Integer.parseInt(userInput) - 1);
            return;
        }

        //Editing contact
        if (menuState == MENU_STATE.editContact && userInput.matches("\\d+") && !userInput.equals("0")) {
            if (Integer.parseInt(userInput) > contactEntries.size()) {
                printError = true;
                decideMenu(String.valueOf(menuState));
                return;
            }
            decideMenu("whatToEdit", Integer.parseInt(userInput) - 1);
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
                    case mainMenu: decideMenu("exit"); return;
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
                    case addContact -> addContactEntry();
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
    String parseUserInputEditContact(String userInput) {
        return switch (userInput) {
            case "1", "first", "firstname", "first name", "name" -> "firstName";
            case "2", "surname", "last name", "lastname" -> "surname";
            case "3", "email", "e-mail" -> "email";
            case "4", "phone number", "phone", "phone nr" -> "phonenr";
            case "5", "relation" -> "relation";
            case "6", "war", "at war" -> "atWar";
            case "7", "level", "lvl" -> "lvl";
            case "0", "back", "prev", "previous" -> "back";
            case null, default -> "none";
        };
    }

    void addressMenuLogic() {
        isInputValid = false;
        while (!isInputValid) {
            String userInput = promptUser();
            parseUserInput(userInput);
        }
    }


    void openingScreen() {
        clearScreen();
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
        clearScreen();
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
        }
    }

}
