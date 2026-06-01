package student;

public enum StudentType {
    WUNDERKIND("Вундеркинд"),
    FITNESS_MANIAC("Фитнес маниак"),
    LUCKY("Калитко");

    private final String displayName;

    StudentType(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
