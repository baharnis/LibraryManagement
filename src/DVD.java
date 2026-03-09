public class DVD extends Material {
    private boolean isWatched;

    public DVD(String id, String title, int year) {
        super(id, title, year);
        this.isWatched = false;
    }

    public void watch() {
        isWatched = true;
        System.out.println("You are watching: " + title);
    }

    @Override
    public String toString() {
        String status = isWatched ? "watched" : "not watched";
        return "ID: " + id + ", Title: " + title + ", Year: " + year + ", Status: " + status;
    }

    @Override
    public String toFileFormat() {
        return  "DVD" + "," + id + "," + title + "," + year + ",";
    }
}
