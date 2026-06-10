package edu.miu.patientsappointmentsbookingapp.model;

import lombok.Getter;
import java.time.LocalDate;
import java.time.Period;

@Getter
public class Patient {

    private Long patientId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String mailingAddress;
    private LocalDate dateOfBirth;

    public Patient(Long patientId,
                   String firstName,
                   String lastName,
                   String phoneNumber,
                   String email,
                   String mailingAddress,
                   LocalDate dateOfBirth) {

        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.mailingAddress = mailingAddress;
        this.dateOfBirth = dateOfBirth;
    }

    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
