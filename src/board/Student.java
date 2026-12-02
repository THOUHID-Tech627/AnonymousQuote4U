package board;

public final class Student {
    private final String name;

    public Student(String name) {
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    
    public String toString() {
        return name;
    }
}