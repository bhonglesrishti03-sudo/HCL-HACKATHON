package hospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public record Appointment(
        int id,
        int patientId,
        String patientName,
        int doctorId,
        String doctorName,
        LocalDate date,
        LocalTime time,
        double fee,
        AppointmentStatus status
) {

    public Appointment withStatus(AppointmentStatus newStatus) {

        return new Appointment(
                id,
                patientId,
                patientName,
                doctorId,
                doctorName,
                date,
                time,
                fee,
                newStatus
        );
    }

    @Override
    public String toString() {

        DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("hh:mm a");

        return """
                Appointment ID : %d
                Patient         : %s (ID: %d)
                Doctor          : %s (ID: %d)
                Date            : %s
                Time            : %s
                Consultation Fee: Rs.%.2f
                Status          : %s
                """.formatted(
                id,
                patientName,
                patientId,
                doctorName,
                doctorId,
                date.format(dateFormat),
                time.format(timeFormat),
                fee,
                status
        );
    }
}