public abstract class Material {
    protected String id;
    protected String title;
    protected int year;

    public Material(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public int getYear() { return year; }

    public abstract String toFileFormat();

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Year: " + year;
    }
}

