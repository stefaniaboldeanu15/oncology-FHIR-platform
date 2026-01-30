package org.app.oncologyfhir.mapper.treatment;

import org.app.oncologyfhir.dto.treatment.CancerRelatedMedicationAdministrationDTO;
import org.hl7.fhir.r4.model.CodeableConcept;
import org.hl7.fhir.r4.model.MedicationAdministration;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface  CancerRelatedMedicationAdministrationMapper {
    //FHIR  -> DTO
    @Mapping(target = "medicationAdministrationId", source = "entity.id")
    @Mapping(target = "medicationRequestId", source = "entity.request.reference")

    @Mapping(target = "medicationName", source = "entity.medication.concept.text")
    @Mapping(target = "medicationCode", source = "entity.medication.concept.coding[0].code")
    @Mapping(target = "medicationSystem", source = "entity.medication.concept.coding[0].system")
    @Mapping(target = "medicationDisplay", source = "entity.medication.concept.coding[0].display")

    @Mapping(target = "administrationDate", source = "entity.effectiveDateTimeType.valueAsString")
    @Mapping(target = "route", source = "")
    @Mapping(target = "administeredDose", source = "")
    @Mapping(target = "doseUnit", source = "")

    @Mapping(target = "treatmentIntent", source = "")
    @Mapping(target = "normalizationBasis", source = "")

    @Mapping(target = "status", source = "entity.status")
    @Mapping(target = "statusReason", source = "entity.statusReason[0].coding[0].code")

    CancerRelatedMedicationAdministrationDTO toDto (MedicationAdministration entity);

}
