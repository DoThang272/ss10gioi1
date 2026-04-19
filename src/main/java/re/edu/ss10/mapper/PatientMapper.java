package re.edu.ss10.mapper;

import org.springframework.stereotype.Component;
import re.edu.ss10.dto.request.PatientRequest;
import re.edu.ss10.dto.response.PatientResponse;
import re.edu.ss10.entity.Patient;

@Component
public class PatientMapper {
    public Patient toEntity(PatientRequest request) {
        if (request == null) {
            return null;
        }

        return Patient.builder()
                .name(request.getName())
                .age(request.getAge())
                .email(request.getEmail())
                .build();
    }

    public PatientResponse toResponse(Patient patient) {
        if (patient == null) {
            return null;
        }

        return PatientResponse.builder()
                .id(patient.getId())
                .name(patient.getName())
                .age(patient.getAge())
                .email(patient.getEmail())
                .build();
    }

    public void updateEntity(Patient patient, PatientRequest request) {
        patient.setName(request.getName());
        patient.setAge(request.getAge());
        patient.setEmail(request.getEmail());
    }
}
