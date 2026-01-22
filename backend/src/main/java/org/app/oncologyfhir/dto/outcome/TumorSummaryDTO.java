package org.app.oncologyfhir.dto.outcome;

import lombok.Getter;
import lombok.Setter;

/*
| DTO field          | FHIR source                                             | Notes / Explanation            |
| ------------------ | ------------------------------------------------------- | ------------------------------ |
| `tumorId`          | `BodyStructure.identifier.value`                        | Persistent tumor identifier    |
| `bodyLocation`     | `BodyStructure.location.text`                           | Anatomical location            |
| `laterality`       | `BodyStructure.locationQualifier`                       | Left / Right                   |
| `tumorSizeMethod`  | `Observation.method.text`                               | Imaging / pathology method     |
| `longestDimension` | `Observation.component[LongestDimension].valueQuantity` | Primary tumor size             |
| `otherDimensions`  | `Observation.component[OtherDimension].valueQuantity`   | Secondary measurements         |
| `sizeUnit`         | `Observation.component.valueQuantity.unit`              | mm / cm                        |
| `diseaseStatus`    | `Observation.code` (Disease Status)                     | Active, remission, progression |
| `evidenceType`     | `Observation.method` or extension                       | Imaging, pathology             |

 */
@Setter
@Getter
public class TumorSummaryDTO {
    private String tumorId;
    private String bodyLocation;
    private String laterality;
    private String tumorSizeMethod;
    private String longestDimension;
    private String otherDimensions;
    private String sizeUnit;
    private String diseaseStatus;
    private String evidenceType;
}
