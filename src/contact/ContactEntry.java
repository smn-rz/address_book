package contact;


public class ContactEntry {
    //contructor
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
    boolean isNameValid(String newName) {
        return !newName.matches(".*\\d+.*") && !newName.isBlank() && newName.matches("[A-Za-z]");
    }

    boolean isEmailValid(String newEmail) {
        return newEmail.matches("^[A-Za-z0-9._+'!=#$&*-]{2,}@[A-Za-z0-9-]+\\.[A-Za-z]{1,}\\.?[A-Za-z]*[^\\.]+[A-Za-z]*$") && !newEmail.isBlank();
    }

    boolean isPhoneValid(String newNumber) {
        return newNumber.matches(".*\\d.*");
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
    public String isAtWarString() {if (atWar) {return "At war";} else { return "Not at war";}}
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
        if (entryPhone.length() >= 9 && entryPhone.length() <= 12 && isPhoneValid(entryPhone)) {
        this.entryPhone = entryPhone;
    }}

    public void setEntryCurrentRelation(String entryCurrentRelation) {
        switch (entryCurrentRelation.toLowerCase()) {
            case "exalted" -> {this.entryCurrentRelation = EntryRelation.exalted;}
            case "honored" -> {this.entryCurrentRelation = EntryRelation.honored;}
            case "friendly" -> {this.entryCurrentRelation = EntryRelation.friendly;}
            case "neutral" -> {this.entryCurrentRelation = EntryRelation.neutral;}
            case "unfriendly" -> {this.entryCurrentRelation = EntryRelation.unfriendly;}
            case "hostile" -> {this.entryCurrentRelation = EntryRelation.hostile;}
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
                "\n|      \t\t" + isAtWarString() + "\n";

    }
}
