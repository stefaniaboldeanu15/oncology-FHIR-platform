package org.app.oncologyfhir.dto.patient;

import lombok.Getter;
import lombok.Setter;
import org.app.oncologyfhir.dto.shared.TreatmentSummaryDto;
import org.app.oncologyfhir.dto.shared.TumorMarkerDto;

import java.util.List;

/*
PatientClinicalSummaryDto
- patientId
- cancerType
- cancerStage

- tumorMarkers : List<TumorMarkerDto>
- currentTreatments : List<TreatmentSummaryDto>
 */
@Setter
@Getter
public class PatientClinicalSummaryDto {

    private String patientId; // server id
    private String socialId; // social security identifier
    private String cancerType; // Clinical data
    private String cancerStage;
    private String diagnosisDate;
    private List<TumorMarkerDto> tumorMarkers;
    private List<TreatmentSummaryDto> currentTreatments;


}
