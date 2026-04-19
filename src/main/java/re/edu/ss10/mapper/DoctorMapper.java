package re.edu.ss10.mapper;

import org.springframework.stereotype.Component;
import re.edu.ss10.dto.request.DoctorDtoRequest;
import re.edu.ss10.dto.response.DoctorDtoResponse;
import re.edu.ss10.entity.Doctor;

@Component
public class DoctorMapper {
    public Doctor toEntity(DoctorDtoRequest request){
        if (request == null){
            return null;
        }
        return Doctor.builder()
                .fullName(request.getFullName())
                .specialization(request.getSpecialization())
                .age(request.getAge())
                .email(request.getEmail())
                .phoneNumber((request.getPhoneNumber()))
                .build();
    }

    public DoctorDtoResponse toResponse(Doctor doctor){
        if (doctor == null){
            return null;
        }
        return DoctorDtoResponse.builder()
                .id(doctor.getId())
                .fullName(doctor.getFullName())
                .specialization(doctor.getSpecialization())
                .age(doctor.getAge())
                .email(doctor.getEmail())
                .phoneNumber(doctor.getPhoneNumber())
                .build();
    }

    public void updateEntity(Doctor doctor , DoctorDtoRequest request){
        doctor.setFullName(request.getFullName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setEmail(request.getEmail());
        doctor.setPhoneNumber(request.getPhoneNumber());
    }

}
