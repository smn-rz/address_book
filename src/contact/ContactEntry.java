package contact;


import java.util.ArrayList;

public class ContactEntry {
    //constructor
    public ContactEntry(String entryFirstName, String entrySurname, String entryEmail, String entryPhone, EntryRelation entryCurrentRelation, boolean atWar, int entryLevel) {
        this.entryFirstName = entryFirstName;
        this.entrySurname = entrySurname;
        this.entryEmail = entryEmail;
        this.entryPhone = entryPhone;
        this.entryCurrentRelation = entryCurrentRelation;
        this.atWar = atWar;
        this.entryLevel = entryLevel;
    }


    //Contact Info
    private String entryFirstName;
    private String entrySurname;
    private String entryEmail;
    private String entryPhone;
    public enum EntryRelation {
        exalted,
        honored,
        friendly,
        neutral,
        unfriendly,
        hostile
    }
    private EntryRelation entryCurrentRelation;
    private boolean atWar;
    private int entryLevel;

    //methods
    public static boolean isNameValid(String name) {
        return !name.matches(".*\\d+.*") && name.matches("[A-Za-z]+\\s*[A-Za-z]*");
    }

    public static String whyIsNameInvalid(String name) {
        return name.matches(".*\\d+.*") ? "containsDigits" : "unknownCharacter";
    }

    public static boolean isEmailValid(String email) {
        return email.matches("^[A-Za-z0-9._+'!=#$&*-]+@[A-Za-z0-9-]+\\.[A-Za-z]+$") && !email.isEmpty();
    }

    public static String whyIsEmailInvalid(String email) {
        return email.isEmpty() ? "empty" : !email.contains("@") ? "noAtSign" : email.matches("^@.*") ? "noUsername" : !email.matches("@[A-Za-z0-9-]+\\.[A-Za-z]+$") ? "invalidDomainName" : "unknownCharacter";
    }

    public static boolean isPhoneValid(String phonenr) {
        return phonenr.matches("\\d{9,12}");
    }

    public static String whyIsPhoneInvalid(String phonenr) {
        return phonenr.isEmpty() ? "empty" : !phonenr.matches("\\d+") ? "notJustDigits" : phonenr.length() < 9 ? "tooShort" : "tooLong";
    }

    public static boolean isRelationValid(String relation) {
        return relation.equalsIgnoreCase("exalted")
                || relation.equalsIgnoreCase("honored")
                || relation.equalsIgnoreCase("friendly")
                || relation.equalsIgnoreCase("neutral")
                || relation.equalsIgnoreCase("unfriendly")
                || relation.equalsIgnoreCase("hostile");
    }

    public static String whyIsRelationInvalid(String relation) {
        return relation.isEmpty() ? "empty" : "";
    }

    public static boolean isLevelValid(String lvl) {
        return lvl.matches("\\d+") && (Integer.parseInt(lvl) > 0 && Integer.parseInt(lvl) <= 60);
    }

    public static String whyIsLevelInvalid(String lvl) {
        return lvl.isEmpty() ? "empty" : !lvl.matches("\\d+") ? "notJustDigits" : (Integer.parseInt(lvl) <= 0 || Integer.parseInt(lvl) > 60) ? "outsideRange" : "";
    }

    //getters
    public String getEntryFirstName() {return entryFirstName;}
    public String getEntrySurname() {return entrySurname;}
    public String getEntryEmail() {return entryEmail;}
    public String getEntryPhone() {return entryPhone;}
    public String getEntryCurrentRelation() {
        String str = String.valueOf(entryCurrentRelation);
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
    public boolean isAtWar() {return atWar;}
    public String isAtWarString() {return atWar ? "At war" : "Not at war";}
    public int getEntryLevel() {return entryLevel;}

    //setters
    public void setEntryFirstName(String entryFirstName) {
        if (isNameValid(entryFirstName)) {
            this.entryFirstName = entryFirstName;
        }}

    public void setEntrySurname(String entrySurname) {
        if (isNameValid(entrySurname)) {
            this.entrySurname = entrySurname;
        }}

    public void setEntryEmail(String entryEmail) {
        if (isEmailValid(entryEmail)) {
            IO.println("Email valid");
            this.entryEmail = entryEmail;
        }
        IO.println("Email Invalid");
    }

    public void setEntryPhone(String entryPhone) {
        if (isPhoneValid(entryPhone)) {
        this.entryPhone = entryPhone;
    }}

    public void setEntryCurrentRelation(EntryRelation entryCurrentRelation) {
        switch (entryCurrentRelation) {
            case exalted -> {this.entryCurrentRelation = EntryRelation.exalted;}
            case honored -> {this.entryCurrentRelation = EntryRelation.honored;}
            case friendly -> {this.entryCurrentRelation = EntryRelation.friendly;}
            case neutral -> {this.entryCurrentRelation = EntryRelation.neutral;}
            case unfriendly -> {this.entryCurrentRelation = EntryRelation.unfriendly;}
            case hostile -> {this.entryCurrentRelation = EntryRelation.hostile;}
            default -> {/* Put error here */}
        }
    }

    public void setAtWar(boolean atWar) {
        this.atWar = atWar;
    }

    public void setEntryLevel(int entryLevel) {
        if (entryLevel > this.entryLevel) {
            this.entryLevel = entryLevel;
        }
    }

    //print
    @Override
    public String toString() {
        return
                "| " + entryFirstName + " " + entrySurname + "\tLvl: " + entryLevel +
                "\n|      E-mail:\n|      \t\t" + entryEmail +
                "\n|      Phone Number:\n|      \t\t" + entryPhone +
                "\n|      Reputation:\n|      \t\t" + getEntryCurrentRelation() +
                "\n|      \t\t" + isAtWarString();

    }
}
