package hospital;

public record Doctor(
        int id,
        String name,
        String specialization,
        double fee
) {

    @Override
    public String toString() {
        return String.format(
                "ID: %d | %-12s | %-15s | Fee: Rs.%.2f",
                id, name, specialization, fee
        );
    }
}