package model;

public class Facility {
    public int id;
    public String name;
    public String type;
    public int usage;

    public Facility(int id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.usage = 0;
    }

    public String toString() {
        return id + " - " + name + " (" + type + ") Usage: " + usage;
    }
}