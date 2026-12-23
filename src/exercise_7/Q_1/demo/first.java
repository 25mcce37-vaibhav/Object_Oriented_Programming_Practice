package exercise_7.Q_1.demo;

public enum first {
    LOW("low level"),
    HIGH("high level"),
    MEDIUM("medium level");

    private String description;
    private first(String description){
        this.description = description;

    }
    public String getDescription(){
        return description;
    }
}
