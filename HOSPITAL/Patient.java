package hospital;

public record Patient(
        int id,
        String name,
        int age,
        String phone
) {

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Name: %-12s | Age: %d | Phone: %s",
                id, name, age, phone
        );
    }
}