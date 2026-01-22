package org.app.oncologyfhir.dto.practitioner;
/*
PractitionerPatientSummaryDto
- patientId
- fullName
- age
- gender

- cancerType
- cancerStage

- lastVisitDate
- treatmentStatus
 */

public class PractitionerPatientSummaryDTO {

    private String patientId;
    private String socialId;
    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;
    private String dateOfDeath;

    private String cancerType;
    private String cancerStage;

    private String lastVisitDate;
    private String treatmentStatus;


}
