package contact;

public class ContactEntry {
    private String entryName;
    private String entryEmail;
    private int entryPhone;
    public static enum EntryRelation {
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
        return !newName.matches(".*\\d+.*") && !newName.isBlank();
    }

    boolean isEmailValid(String newEmail) {
        return newEmail.matches("^[A-Za-z0-9._+'!=#$&*-]{2,}@[A-Za-z0-9-]+\\.[A-Za-z]{1,}\\.?[A-Za-z]*[^\\.]+[A-Za-z]*$") && !newEmail.isBlank();
    }

    //getters
    public String getEntryName() {return entryName;}
    public String getEntryEmail() {return entryEmail;}
    public int getEntryPhone() {return entryPhone;}
    public EntryRelation getEntryCurrentRelation() {return entryCurrentRelation;}
    public boolean isAtWar() {return atWar;}
    public int getEntryLevel() {return entryLevel;}

    //setters
    public void setEntryName(String entryName) {
        if (isNameValid(entryName)) {
            this.entryName = entryName;
        }}

    public void setEntryEmail(String entryEmail) {
        if (isEmailValid(entryEmail)) {
            IO.println("Email valid");
            this.entryEmail = entryEmail;
        }
        IO.println("Email Invalid");
    }

    public void setEntryPhone(int entryPhone) {
        if (String.valueOf(entryPhone).length() >= 9 && String.valueOf(entryPhone).length() <= 12) {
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
}
