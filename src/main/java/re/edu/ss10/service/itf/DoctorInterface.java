package re.edu.ss10.service.itf;

import re.edu.ss10.dto.request.DoctorDtoRequest;
import re.edu.ss10.dto.response.DoctorDtoResponse;
import re.edu.ss10.entity.Doctor;

import java.util.List;

public interface DoctorInterface {
    List<DoctorDtoResponse> getAllDoctor();
    DoctorDtoResponse getDoctorById(Long id);
    DoctorDtoResponse createDoctor(DoctorDtoRequest doctor);
    DoctorDtoResponse updateDoctor(Long id ,DoctorDtoRequest doctor);
    void deleteDoctor(Long id);

}
