package hospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class HospitalService {

    // Predefined doctors using List.of()
    private final List<Doctor> doctors = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    // Predefined patients using Map.of()
    private final Map<Integer, Patient> patients = Map.of(
            201, new Patient(201, "Rahul", 25, "9876543210"),
            202, new Patient(202, "Sneha", 30, "9876543211"),
            203, new Patient(203, "Aarav", 22, "9876543212"),
            204, new Patient(204, "Priya", 28, "9876543213"),
            205, new Patient(205, "Karan", 35, "9876543214")
    );

    private final List<Appointment> appointments = new ArrayList<>();

    private final AtomicInteger appointmentIdGenerator =
            new AtomicInteger(5001);

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public List<Appointment> getAppointmentsSnapshot() {
        return List.copyOf(appointments);
    }

    // Search doctor by ID
    public Optional<Doctor> findDoctorById(int doctorId) {

        return doctors.stream()
                .filter(doctor -> doctor.id() == doctorId)
                .findFirst();
    }

    // Search patient by ID
    public Optional<Patient> findPatientById(int patientId) {

        return Optional.ofNullable(patients.get(patientId));
    }

    // Search appointment by ID
    public Optional<Appointment> findAppointmentById(int appointmentId) {

        return appointments.stream()
                .filter(appointment -> appointment.id() == appointmentId)
                .findFirst();
    }

    // Display all doctors
    public void displayAllDoctors() {

        System.out.println("\n========== DOCTOR LIST ==========");

        java.util.function.Supplier<List<Doctor>> doctorSupplier =
                () -> doctors;

        Consumer<Doctor> doctorPrinter =
                System.out::println;

        doctorSupplier.get().forEach(doctorPrinter);
    }

    // Search doctors by specialization
    public void searchDoctorsBySpecialization(String specialization) {

        String searchText = specialization.strip();

        Predicate<Doctor> specializationMatch =
                doctor -> doctor.specialization()
                        .equalsIgnoreCase(searchText);

        List<Doctor> result = doctors.stream()
                .filter(specializationMatch)
                .toList();

        if (result.isEmpty()) {
            System.out.println(
                    "No doctor found for specialization: " + searchText
            );
        } else {
            result.forEach(System.out::println);
        }
    }

    // Filter doctors whose fees are above 600
    public void displayDoctorsWithFeeAbove600() {

        System.out.println(
                "\nDoctors with consultation fee above Rs.600:"
        );

        Predicate<Doctor> feeCondition =
                doctor -> doctor.fee() > 600;

        doctors.stream()
                .filter(feeCondition)
                .forEach(System.out::println);
    }

    // Sort doctors by consultation fee
    public void sortDoctorsByFee() {

        System.out.println(
                "\nDoctors sorted by consultation fee:"
        );

        Function<Doctor, Double> feeMapper = Doctor::fee;

        doctors.stream()
                .sorted(Comparator.comparing(feeMapper))
                .forEach(System.out::println);
    }

    // Book appointment
    public boolean bookAppointment(
            int patientId,
            int doctorId,
            LocalDate date,
            LocalTime time
    ) {

        Optional<Patient> patientOptional =
                findPatientById(patientId);

        Optional<Doctor> doctorOptional =
                findDoctorById(doctorId);

        // Validate patient
        if (patientOptional.isEmpty()) {
            System.out.println("Invalid Patient ID.");
            return false;
        }

        // Validate doctor
        if (doctorOptional.isEmpty()) {
            System.out.println("Invalid Doctor ID.");
            return false;
        }

        // Prevent past appointments
        if (date.isBefore(LocalDate.now())) {
            System.out.println(
                    "Cannot book an appointment in the past."
            );
            return false;
        }

        // Check duplicate booking
        boolean duplicateExists = appointments.stream()
                .anyMatch(appointment ->
                        appointment.doctorId() == doctorId
                        && appointment.date().equals(date)
                        && appointment.time().equals(time)
                        && appointment.status()
                        == AppointmentStatus.BOOKED
                );

        if (duplicateExists) {
            System.out.println(
                    "This doctor already has a booking at that date and time."
            );
            return false;
        }

        Patient patient = patientOptional.orElseThrow();
        Doctor doctor = doctorOptional.orElseThrow();

        // Automatically generate appointment ID
        Appointment appointment = new Appointment(
                appointmentIdGenerator.getAndIncrement(),
                patient.id(),
                patient.name(),
                doctor.id(),
                doctor.name(),
                date,
                time,
                doctor.fee(),
                AppointmentStatus.BOOKED
        );

        appointments.add(appointment);

        System.out.println("\n========== CONFIRMATION ==========");
        System.out.println(appointment);

        System.out.println("Appointment booked successfully!");

        return true;
    }

    // Display all appointments
    public void displayAllAppointments() {

        System.out.println("\n========== ALL APPOINTMENTS ==========");

        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        appointments.forEach(System.out::println);
    }

    // Search appointment
    public void searchAppointment(int appointmentId) {

        findAppointmentById(appointmentId)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println(
                                "Appointment not found."
                        )
                );
    }

    // Cancel appointment
    public boolean cancelAppointment(int appointmentId) {

        Optional<Appointment> appointmentOptional =
                findAppointmentById(appointmentId);

        if (appointmentOptional.isEmpty()) {
            System.out.println("Appointment not found.");
            return false;
        }

        Appointment existing = appointmentOptional.get();

        if (existing.status() == AppointmentStatus.CANCELLED) {
            System.out.println(
                    "Appointment is already cancelled."
            );
            return false;
        }

        int index = appointments.indexOf(existing);

        appointments.set(
                index,
                existing.withStatus(AppointmentStatus.CANCELLED)
        );

        System.out.println(
                "Appointment cancelled successfully."
        );

        return true;
    }

    // Display today's appointments
    public void displayTodaysAppointments() {

        LocalDate today = LocalDate.now();

        List<Appointment> todaysAppointments =
                appointments.stream()
                        .filter(appointment ->
                                appointment.date().equals(today))
                        .toList();

        System.out.println(
                "\nAppointments scheduled for today (" + today + "):"
        );

        if (todaysAppointments.isEmpty()) {
            System.out.println(
                    "No appointments scheduled for today."
            );
        } else {
            todaysAppointments.forEach(System.out::println);
        }
    }

    // Sealed interface + pattern matching
    public void executeCommand(AppointmentCommand command) {

        if (command instanceof AppointmentCommand.Book book) {

            bookAppointment(
                    book.patientId(),
                    book.doctorId(),
                    book.date(),
                    book.time()
            );

        } else if (command instanceof AppointmentCommand.Cancel cancel) {

            cancelAppointment(cancel.appointmentId());
        }
    }
}