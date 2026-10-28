public class Plane {
    private String id;
    private int timestamp;
    public Plane(String id, int timestamp) {
        this.id = id;
        this.timestamp = timestamp;
    }
    public int getTimestamp() {
        return this.timestamp;
    }
    public String getId() {
        return this.id;
    }
}