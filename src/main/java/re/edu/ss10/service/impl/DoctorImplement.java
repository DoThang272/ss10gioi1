package re.edu.ss10.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.edu.ss10.dto.request.DoctorDtoRequest;
import re.edu.ss10.dto.response.DoctorDtoResponse;
import re.edu.ss10.entity.Doctor;
import re.edu.ss10.exception.ResourceNotFoundException;
import re.edu.ss10.mapper.DoctorMapper;
import re.edu.ss10.repository.DoctorRepository;
import re.edu.ss10.service.itf.DoctorInterface;

import javax.print.Doc;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorImplement implements DoctorInterface {
    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public List<DoctorDtoResponse> getAllDoctor() {
        return doctorRepository.findAll()
                .stream()
                .map(doctorMapper::toResponse)
                .toList();
    }

    @Override
    public DoctorDtoResponse getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Khogn tim thay bac si co id: "+id));
        return doctorMapper.toResponse(doctor);
    }

    @Override
    public DoctorDtoResponse createDoctor(DoctorDtoRequest doctorDtoRequest) {
        if (doctorRepository.existsByEmail(doctorDtoRequest.getEmail())){
            throw new RuntimeException("Doctor's email is exist");
        }
        Doctor doctor = doctorMapper.toEntity(doctorDtoRequest);
        Doctor saveDoctor = doctorRepository.save(doctor);

        return doctorMapper.toResponse(saveDoctor);
    }

    @Override
    public DoctorDtoResponse updateDoctor(Long id, DoctorDtoRequest request) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bác sĩ với id: " + id));

        doctorMapper.updateEntity(doctor, request);
        Doctor updatedDoctor = doctorRepository.save(doctor);

        return doctorMapper.toResponse(updatedDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bác sĩ với id: " + id));
        doctorRepository.delete(doctor);
    }
}
