public enum PetType {
    CAT("кот"),
    DOG("собака");

    private final String label;

    PetType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}