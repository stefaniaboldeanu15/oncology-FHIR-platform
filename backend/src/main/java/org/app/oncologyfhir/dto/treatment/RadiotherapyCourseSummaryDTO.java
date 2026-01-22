package org.app.oncologyfhir.dto.treatment;

import lombok.Getter;
import lombok.Setter;

/*
| DTO field                | FHIR source                                       | Notes / Explanation                   |
| ------------------------ | ------------------------------------------------- | ------------------------------------- |
| `radiotherapyCourseId`   | `Procedure.id` (RT course)                        | Logical ID representing the RT course |
| `courseName`             | `Procedure.code.text`                             | e.g. *“Adjuvant breast radiotherapy”* |
| `indication`             | `Procedure.reasonReference → Condition.code.text` | Cancer indication                     |
| `treatmentIntent`        | **Extension** (ProcedureIntent)                   | CURATIVE, ADJUVANT, PALLIATIVE        |
| `status`                 | `Procedure.status`                                | in-progress, completed, stopped       |
| `startDate`              | `Procedure.performedPeriod.start`                 | Course start                          |
| `endDate`                | `Procedure.performedPeriod.end`                   | Course end                            |
| `targetBodySite`         | `Procedure.bodySite.text`                         | Breast, lung, prostate                |
| `laterality`             | `Procedure.bodySite.extension`                    | Left / Right / Bilateral              |
| `locationQualifier`      | `Procedure.bodySite.extension`                    | Upper lobe, chest wall, etc.          |
| `modality`               | `Procedure.usedCode.text`                         | Photon, Proton, Electron              |
| `technique`              | `Procedure.usedCode.extension`                    | IMRT, VMAT, SBRT                      |
| `numberOfSessions`       | `Procedure.extension` (No. Sessions)              | Planned or delivered sessions         |
| `totalDose`              | `Procedure.extension`                             | Total dose delivered                  |
| `doseUnit`               | `Procedure.extension`                             | Gy                                    |
| `bodyVolume`             | `BodyStructure.includedStructure.structure        | Code that represents the included structure - Binding: SNOMED CT Body Structures (Example)                         |
| `bodyLaterality`         | `BodyStructure.includedStructure.laterality       |value set
 */
@Setter
@Getter
public class RadiotherapyCourseSummaryDTO {
    private String radiotherapyCourseId;
    private String courseName;
    private String indication;
    private String treatmentIntent;
    private String status;
    private String startDate;
    private String endDate;
    private String targetBodySite;
    private String laterality;
    private String locationQualifier;
    private String modality;
    private String technique;
    private String numberOfSessions;
    private String totalDose;
    private String doseUnit;
    private String bodyVolume;
    private String bodyLaterality;


}
