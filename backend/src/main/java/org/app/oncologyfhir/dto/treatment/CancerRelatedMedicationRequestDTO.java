package org.app.oncologyfhir.dto.treatment;

import lombok.Getter;
import lombok.Setter;
/*
| DTO field             | FHIR source                                                                        | Notes / Explanation                                      |
| --------------------- | ---------------------------------------------------------------------------------- | -------------------------------------------------------- |
| `medicationRequestId` | `MedicationRequest.id`                                                             | FHIR **logical ID** (technical identity, safe to expose) |
| `medicationName`      | `MedicationRequest.medication[x].concept.text`                                     | Human-readable drug name                                 |
| `medicationCode`      | `MedicationRequest.medication[x].concept.coding.code`                              | RxNorm / ATC / local code                                |
| `indication`          | `MedicationRequest.reasonCode.text` **or** `reasonReference → Condition.code.text` | Why the medication was prescribed (cancer indication)    |
| `treatmentIntent`     | **Extension** on `MedicationRequest` (ProcedureIntent)                             | CURATIVE, ADJUVANT, PALLIATIVE, etc.                     |
| `statusReason`        | **Extension** or `MedicationRequest.statusReason.text`                             | Why therapy was stopped/held/changed                     |
| `normalizationBasis`  | **Extension** on `MedicationRequest` (NormalizationBasis)                          | BSA, WEIGHT, FIXED                                       |
| `status`              | `MedicationRequest.status`                                                         | active, completed, stopped                               |
| `startDate`           | `MedicationRequest.authoredOn`                                                     | When the request was created                             |
| `endDate`             | `MedicationRequest.dispenseRequest.validityPeriod.end` **or** inferred             | Optional — end of intended treatment                     |

 */

@Setter
@Getter
public class CancerRelatedMedicationRequestDTO {
    private String medicationRequestId;

    // Medication
    private String medicationName;
    private String medicationCode;

    // Reason
    private String indication;

    // Oncology context
    private String treatmentIntent;      // Procedure Intent
    private String statusReason;          // Status Reason
    private String normalizationBasis;    // Normalization Basis

    // Core status
    private String status;

    // Timeline
    private String startDate;
    private String endDate;

}
