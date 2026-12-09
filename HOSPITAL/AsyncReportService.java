package hospital;

import java.util.List;
import java.util.concurrent.*;

public class AsyncReportService {

    private final HospitalAnalytics analytics;

    public AsyncReportService(HospitalAnalytics analytics) {
        this.analytics = analytics;
    }

    public void generateAsyncReport(
            List<Appointment> appointments
    ) {

        ExecutorService executor =
                Executors.newFixedThreadPool(2);

        try {

            // TASK 1: Calculate appointment statistics
            Callable<HospitalAnalytics.AppointmentStats>
                    statisticsTask =
                    () -> analytics.calculateStatistics(appointments);

            Future<HospitalAnalytics.AppointmentStats>
                    statisticsFuture =
                    executor.submit(statisticsTask);

            // TASK 2: Calculate revenue asynchronously
            CompletableFuture<Double> revenueFuture =
                    CompletableFuture.supplyAsync(
                            () -> analytics.calculateRevenue(appointments),
                            executor
                    );

            // thenApply transforms the result
            CompletableFuture<String> revenueTextFuture =
                    revenueFuture.thenApply(
                            revenue ->
                                    "Total Revenue: Rs.%.2f".formatted(revenue)
                    );

            // Retrieve statistics from Future
            HospitalAnalytics.AppointmentStats stats =
                    statisticsFuture.get();

            System.out.println(
                    "\n========== ASYNC HOSPITAL REPORT =========="
            );

            System.out.println(
                    "Total Appointments     : "
                            + stats.totalAppointments()
            );

            System.out.println(
                    "Booked Appointments    : "
                            + stats.bookedAppointments()
            );

            System.out.println(
                    "Cancelled Appointments : "
                            + stats.cancelledAppointments()
            );

            // thenAccept consumes the result
            revenueTextFuture
                    .thenAccept(System.out::println)
                    .join();

            System.out.println("\nDoctor Wise Appointments:");

            stats.doctorWiseAppointments().forEach(
                    (doctor, count) ->
                            System.out.println(
                                    doctor + " : " + count
                            )
            );

            System.out.println(
                    "Busiest Doctor: "
                            + stats.busiestDoctor().orElse("N/A")
            );

            System.out.println(
                    "\nAsync report generated successfully!"
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println(
                    "Report generation was interrupted."
            );

        } catch (ExecutionException e) {

            System.out.println(
                    "Unable to generate report: " + e.getCause()
            );

        } finally {

            executor.shutdown();
        }
    }
}