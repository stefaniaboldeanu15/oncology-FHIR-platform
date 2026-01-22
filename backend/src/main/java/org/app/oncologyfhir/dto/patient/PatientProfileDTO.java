package org.app.oncologyfhir.dto.patient;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PatientProfileDTO {

    private String patientId;
    private String patientFirstName;
    private String patientLastName;
    private String patientTelecom;
    private String patientBirthDate;
    private String patientGender;
}
