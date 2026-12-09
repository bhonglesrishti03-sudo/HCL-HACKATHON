package hospital;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class HospitalAnalytics {

    // Record to store appointment statistics
    public record AppointmentStats(
            long totalAppointments,
            long bookedAppointments,
            long cancelledAppointments,
            Map<String, Long> doctorWiseAppointments,
            Optional<String> busiestDoctor
    ) {
    }

    // Calculate appointment statistics
    public AppointmentStats calculateStatistics(
            List<Appointment> appointments
    ) {

        long total = appointments.size();

        Predicate<Appointment> isBooked =
                appointment ->
                        appointment.status() == AppointmentStatus.BOOKED;

        Predicate<Appointment> isCancelled =
                appointment ->
                        appointment.status() == AppointmentStatus.CANCELLED;

        long booked = appointments.stream()
                .filter(isBooked)
                .count();

        long cancelled = appointments.stream()
                .filter(isCancelled)
                .count();

        // Group appointments by doctor
        Map<String, Long> doctorWise =
                appointments.stream()
                        .collect(Collectors.groupingBy(
                                Appointment::doctorName,
                                LinkedHashMap::new,
                                Collectors.counting()
                        ));

        // Find doctor with maximum appointments
        Optional<String> busiestDoctor =
                doctorWise.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey);

        return new AppointmentStats(
                total,
                booked,
                cancelled,
                doctorWise,
                busiestDoctor
        );
    }

    // Calculate revenue from BOOKED appointments only
    public double calculateRevenue(
            List<Appointment> appointments
    ) {

        return appointments.stream()
                .filter(appointment ->
                        appointment.status() == AppointmentStatus.BOOKED)
                .mapToDouble(Appointment::fee)
                .sum();
    }

    // Generate complete hospital report
    public String generateReport(
            List<Appointment> appointments
    ) {

        var stats = calculateStatistics(appointments);

        var revenue = calculateRevenue(appointments);

        String doctorSection =
                stats.doctorWiseAppointments()
                        .entrySet()
                        .stream()
                        .map(entry ->
                                "%-15s : %d".formatted(
                                        entry.getKey(),
                                        entry.getValue()
                                ))
                        .collect(Collectors.joining("\n"));

        if (doctorSection.isBlank()) {
            doctorSection = "No appointments recorded.";
        }

        return """
                ========== HOSPITAL REPORT ==========

                Total Appointments     : %d
                Booked Appointments    : %d
                Cancelled Appointments : %d

                Total Revenue          : Rs.%.2f

                Doctor Wise Appointments:
                %s

                Busiest Doctor         : %s

                Report Generated Successfully!
                """.formatted(
                stats.totalAppointments(),
                stats.bookedAppointments(),
                stats.cancelledAppointments(),
                revenue,
                doctorSection,
                stats.busiestDoctor().orElse("N/A")
        );
    }
}