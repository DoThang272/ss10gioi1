package re.edu.ss10.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.edu.ss10.dto.request.PatientRequest;
import re.edu.ss10.dto.response.PatientResponse;
import re.edu.ss10.entity.Patient;
import re.edu.ss10.exception.BadRequestException;
import re.edu.ss10.exception.ResourceNotFoundException;
import re.edu.ss10.mapper.PatientMapper;
import re.edu.ss10.repository.PatientRepository;
import re.edu.ss10.service.itf.PatientService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
    public final PatientRepository patientRepository;
    public final PatientMapper patientMapper;

    @Override
    public PatientResponse createPatient(PatientRequest request) {
        if (patientRepository.existsPatientByEmail(request.getEmail())) {
            throw new BadRequestException("Email bệnh nhân đã tồn tại");
        }

        Patient patient = patientMapper.toEntity(request);
        Patient savedPatient = patientRepository.save(patient);

        return patientMapper.toResponse(savedPatient);
    }

    @Override
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findPatientById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bệnh nhân với id: " + id));

        return patientMapper.toResponse(patient);
    }

    @Override
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAllPatients()
                .stream()
                .map(patientMapper::toResponse)
                .toList();
    }

    @Override
    public PatientResponse updatePatient(Long id, PatientRequest request) {
        Patient patient = patientRepository.findPatientById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bệnh nhân với id: " + id));

        patientMapper.updateEntity(patient, request);
        Patient updatedPatient = patientRepository.save(patient);

        return patientMapper.toResponse(updatedPatient);
    }

    @Override
    public void deletePatient(Long id) {
        Patient patient = patientRepository.findPatientById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bệnh nhân với id: " + id));

        patientRepository.delete(patient);
    }
}
