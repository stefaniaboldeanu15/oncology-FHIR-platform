package org.app.oncologyfhir.dto.practitioner;

import lombok.Getter;
import lombok.Setter;
import org.app.oncologyfhir.dto.shared.PractitionerSummaryDto;
import org.app.oncologyfhir.dto.shared.TreatmentSummaryDto;
import org.app.oncologyfhir.dto.shared.TumorMarkerDto;

import java.util.List;

/*
PractitionerPatientDetailDto
- patientId
- fullName = first name + lastname
- age - dateOfBirth
- gender- dateOfBirth

- cancerType
- cancerStage
- diagnosisDate

- tumorMarkers : List<TumorMarkerDto>
- treatments : List<TreatmentSummaryDto>

- careTeam : List<PractitionerSummaryDto>
- notesAllowed : boolean
 */
@Setter
@Getter
public class PractitionerPatientDetailDTO {
    private String patientId;
    private String socialId;
    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;
    private String diagnosisDate;

    private String cancerType;
    private String cancerStage;
    private String diagnosis;

    private List<TumorMarkerDto>tumorMarkers;
    private List<TreatmentSummaryDto>currentTreatments;
    private List<PractitionerSummaryDto> practitioners;

}
