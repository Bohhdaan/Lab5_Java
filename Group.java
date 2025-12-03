public class Group implements Comparable<Group> {
    private final int id;
    private final String title;

    public Group(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }

    @Override
    public int compareTo(Group other) {
        return this.title.compareTo(other.title);
    }

    @Override
    public String toString() {
        return "Group{id=" + id + ", title=\"" + title + "\"}";
    }
}
