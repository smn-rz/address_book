package contact;

public class ContactEntry {
    private String entryName;
    private String entryEmail;
    private int entryPhone;
    enum entryRelation {
        exalted,
        honored,
        friendly,
        neutral,
        unfriendly,
        hostile
    }
    private boolean atWar;
    private int entryLevel;


}
