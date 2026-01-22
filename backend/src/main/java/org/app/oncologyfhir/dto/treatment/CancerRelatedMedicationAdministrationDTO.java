package org.app.oncologyfhir.dto.treatment;

import lombok.Getter;
import lombok.Setter;
/*
| DTO field                      | FHIR source                                                           | Notes / Explanation                                     |
| ------------------------------ | --------------------------------------------------------------------- | ------------------------------------------------------- |
| `medicationAdministrationId`   | `MedicationAdministration.id`                                         | FHIR **logical ID** (used by code, routing, references) |
| `medicationRequestId`          | `MedicationAdministration.request.reference` → `MedicationRequest.id` | Links administration to the original order              |
| `medicationName`               | `MedicationAdministration.medication[x].concept.text`                 | Display name of administered drug                       |
| `medicationCode`               | `MedicationAdministration.medication[x].concept.coding.code`          | RxNorm / ATC / local code                               |
| `administrationDate`           | `MedicationAdministration.effective[x]`                               | Date/time when drug was actually given                  |
| `route`                        | `MedicationAdministration.dosage.route.text`                          | IV, PO, SC, etc.                                        |
| `administeredDose`             | `MedicationAdministration.dosage.dose.value`                          | Actual administered dose                                |
| `doseUnit`                     | `MedicationAdministration.dosage.dose.unit`                           | mg, mg/m², IU, etc.                                     |
| `treatmentIntent`              | **Extension** on `MedicationAdministration` (ProcedureIntent)         | Oncology-specific intent (CURATIVE, PALLIATIVE…)        |
| `normalizationBasis`           | **Extension** on `MedicationAdministration` (NormalizationBasis)      | BSA, WEIGHT, FIXED                                      |
| `status`                       | `MedicationAdministration.status`                                     | completed, in-progress, stopped                         |
| `statusReason`                 | `MedicationAdministration.statusReason.text`                          | Why administration was stopped/modified                 |

 */
@Setter
@Getter
public class CancerRelatedMedicationAdministrationDTO {
    private String medicationAdministrationId;
    private String medicationRequestId; // link with CancerRelatedMedicationRequestDTO
    // Medication
    private String medicationName;
    private String medicationCode;

    // Administration details
    private String administrationDate;
    private String route;              // IV, PO, SC, etc.
    private String administeredDose;
    private String doseUnit;

    // Oncology context
    private String treatmentIntent;    // Procedure Intent
    private String normalizationBasis; // Normalization Basis

    // Status
    private String status;
    private String statusReason;
}
