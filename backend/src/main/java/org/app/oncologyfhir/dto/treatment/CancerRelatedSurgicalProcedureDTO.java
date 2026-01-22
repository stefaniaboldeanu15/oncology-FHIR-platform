package org.app.oncologyfhir.dto.treatment;

import lombok.Getter;
import lombok.Setter;
/*
| DTO field         | FHIR source                               |
| ----------------- | ----------------------------------------- |
| `procedureId`     | `Procedure.id`                            |
| `procedureName`   | `Procedure.code.text`                     |
| `procedureCode`   | `Procedure.code.coding.code`              |
| `indication`      | `Procedure.reasonCode / reasonReference`  |
| `treatmentIntent` | oncology extension (ProcedureIntent)      |
| `performedDate`   | `Procedure.performed[x]`                  |
| `status`          | `Procedure.status`                        |
| `outcome`         | `Procedure.outcome.text`                  |
| `bodySite`        | `Procedure.bodySite`                      |
| `marginStatus`    | pathology-derived extension / Observation |
| `clinicalNote`    | `Procedure.note.text`                     |

 */
@Setter
@Getter
public class CancerRelatedSurgicalProcedureDTO {
    private String procedureId;
    private String procedureName;
    private String procedureCode;
    // Oncology context
    private String treatmentIntent;
    private String normalizationBasis;
    //Time
    private String performedDate;
    //Outcome
    private String status;
    private String outcome;

    // Oncology-specific details
    private String bodySite;    // breast, lung, colon
    private String marginStatus;

    // Optional clinical notes (carefully exposed) - observation
    private String clinicalNote;



}
