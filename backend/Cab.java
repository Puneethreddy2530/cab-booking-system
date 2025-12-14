package backend;

public class Cab {
    private final String id, displayName, category;

    public Cab(String id, String displayName, String category) {
        this.id = id;
        this.displayName = displayName;
        this.category = category;
    }

    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return displayName + " (" + category + ")";
    }
}
