package edu.miu.patientsappointmentsbookingapp;

import edu.miu.patientsappointmentsbookingapp.model.Patient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

@SpringBootApplication
public class PatientsAppointmentsBookingAppApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(PatientsAppointmentsBookingAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Patient[] patients = {

                new Patient(1L,"Daniel","Agar",
                        "(641) 123-0009",
                        "dagar@m.as",
                        "1 N Street",
                        LocalDate.of(1987,1,19)),

                new Patient(2L,"Ana","Smith",
                        null,
                        "asmith@te.edu",
                        null,
                        LocalDate.of(1948,12,5)),

                new Patient(3L,"Marcus","Garvey",
                        "(123) 292-0018",
                        null,
                        "4 East Ave",
                        LocalDate.of(2001,9,18)),

                new Patient(4L,"Jeff","Goldbloom",
                        "(999) 165-1192",
                        "jgold@es.co.za",
                        null,
                        LocalDate.of(1995,2,28)),

                new Patient(5L,"Mary","Washington",
                        null,
                        null,
                        "30 W Burlington",
                        LocalDate.of(1932,5,31))
        };

        Arrays.sort(
                patients,
                Comparator.comparing(Patient::getAge, Comparator.reverseOrder())
        );

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        System.out.println(mapper.writeValueAsString(patients));
    }
}