
package hospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final HospitalService hospital =
            new HospitalService();

    private static final HospitalAnalytics analytics =
            new HospitalAnalytics();

    private static final AsyncReportService asyncReport =
            new AsyncReportService(analytics);

    public static void main(String[] args) {

        System.out.println("""
                
                ==========================================
                  SMART HOSPITAL APPOINTMENT MANAGEMENT
                ==========================================
                """);

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {

                    case 1 -> hospital.displayAllDoctors();

                    case 2 -> {
                        String specialization =
                                readText("Enter specialization: ");

                        hospital.searchDoctorsBySpecialization(
                                specialization
                        );
                    }

                    case 3 -> {
                        int patientId =
                                readInt("Enter Patient ID: ");

                        hospital.findPatientById(patientId)
                                .ifPresentOrElse(
                                        System.out::println,
                                        () -> System.out.println(
                                                "Patient not found."
                                        )
                                );
                    }

                    case 4 -> {
                        int patientId =
                                readInt("Enter Patient ID: ");

                        int doctorId =
                                readInt("Enter Doctor ID: ");

                        LocalDate date =
                                readDate("Enter date (yyyy-MM-dd): ");

                        LocalTime time =
                                readTime("Enter time (HH:mm): ");

                        hospital.executeCommand(
                                new AppointmentCommand.Book(
                                        patientId,
                                        doctorId,
                                        date,
                                        time
                                )
                        );
                    }

                    case 5 -> hospital.displayAllAppointments();

                    case 6 -> {
                        int appointmentId =
                                readInt("Enter Appointment ID: ");

                        hospital.executeCommand(
                                new AppointmentCommand.Cancel(
                                        appointmentId
                                )
                        );
                    }

                    case 7 -> hospital.displayTodaysAppointments();

                    case 8 -> {
                        var stats = analytics.calculateStatistics(
                                hospital.getAppointmentsSnapshot()
                        );

                        System.out.println("""
                                
                                ===== APPOINTMENT STATISTICS =====
                                """);

                        System.out.println(
                                "Total Appointments: "
                                        + stats.totalAppointments()
                        );

                        System.out.println(
                                "Booked Appointments: "
                                        + stats.bookedAppointments()
                        );

                        System.out.println(
                                "Cancelled Appointments: "
                                        + stats.cancelledAppointments()
                        );

                        System.out.println(
                                "Busiest Doctor: "
                                        + stats.busiestDoctor().orElse("N/A")
                        );
                    }

                    case 9 -> {
                        double revenue = analytics.calculateRevenue(
                                hospital.getAppointmentsSnapshot()
                        );

                        System.out.printf(
                                "Total Revenue: Rs.%.2f%n",
                                revenue
                        );
                    }

                    case 10 -> {
                        var stats = analytics.calculateStatistics(
                                hospital.getAppointmentsSnapshot()
                        );

                        System.out.println(
                                "\n===== DOCTOR-WISE APPOINTMENTS ====="
                        );

                        stats.doctorWiseAppointments().forEach(
                                (doctor, count) ->
                                        System.out.println(
                                                doctor + " : " + count
                                        )
                        );
                    }

                    case 11 -> asyncReport.generateAsyncReport(
                            hospital.getAppointmentsSnapshot()
                    );

                    case 12 -> hospital.displayDoctorsWithFeeAbove600();

                    case 13 -> hospital.sortDoctorsByFee();

                    case 14 -> {
                        int appointmentId =
                                readInt("Enter Appointment ID: ");

                        hospital.searchAppointment(appointmentId);
                    }

                    case 15 -> System.out.println(
                            analytics.generateReport(
                                    hospital.getAppointmentsSnapshot()
                            )
                    );

                    case 0 -> {
                        running = false;
                        System.out.println(
                                "\nThank you for using Smart Hospital Management System!"
                        );
                    }

                    default -> System.out.println(
                            "Invalid choice! Please try again."
                    );
                }

            } catch (Exception e) {
                System.out.println(
                        "Something went wrong: " + e.getMessage()
                );
            }
        }

        sc.close();
    }

    private static void displayMenu() {

        System.out.println("""
                
                ------------ MAIN MENU ------------
                1.  Display All Doctors
                2.  Search Doctor by Specialization
                3.  Search Patient by ID
                4.  Book Appointment
                5.  Display All Appointments
                6.  Cancel Appointment
                7.  Display Today's Appointments
                8.  View Appointment Statistics
                9.  View Total Revenue
                10. Doctor-wise Appointment Report
                11. Generate Asynchronous Report
                12. Filter Doctors (Fee > 600)
                13. Sort Doctors by Fee
                14. Search Appointment by ID
                15. Generate Complete Hospital Report
                0.  Exit
                ----------------------------------
                """);
    }

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().strip();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String message) {

        System.out.print(message);

        return sc.nextLine().strip();
    }

    private static LocalDate readDate(String message) {

        while (true) {

            System.out.print(message);

            try {
                return LocalDate.parse(sc.nextLine().strip());
            } catch (DateTimeParseException e) {
                System.out.println(
                        "Invalid date! Use yyyy-MM-dd format."
                );
            }
        }
    }

    private static LocalTime readTime(String message) {

        while (true) {

            System.out.print(message);

            try {
                return LocalTime.parse(sc.nextLine().strip());
            } catch (DateTimeParseException e) {
                System.out.println(
                        "Invalid time! Use HH:mm format."
                );
            }
        }
    }
}

