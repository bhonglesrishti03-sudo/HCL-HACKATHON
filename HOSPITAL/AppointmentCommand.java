package hospital;

import java.time.LocalDate;
import java.time.LocalTime;

public sealed interface AppointmentCommand
        permits AppointmentCommand.Book,
                AppointmentCommand.Cancel {

    record Book(
            int patientId,
            int doctorId,
            LocalDate date,
            LocalTime time
    ) implements AppointmentCommand {
    }

    record Cancel(
            int appointmentId
    ) implements AppointmentCommand {
    }
}