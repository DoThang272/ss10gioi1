package re.edu.ss10.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.ss10.dto.request.PatientRequest;
import re.edu.ss10.dto.response.ApiResponse;
import re.edu.ss10.dto.response.PatientResponse;
import re.edu.ss10.service.itf.PatientService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponse>> createPatient(@Valid @RequestBody PatientRequest request) {
        PatientResponse patient = patientService.createPatient(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<PatientResponse>builder()
                        .status(201)
                        .message("Tạo bệnh nhân thành công")
                        .data(patient)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> getPatientById(@PathVariable Long id) {
        PatientResponse patient = patientService.getPatientById(id);

        return ResponseEntity.ok(
                ApiResponse.<PatientResponse>builder()
                        .status(200)
                        .message("Lấy thông tin bệnh nhân thành công")
                        .data(patient)
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PatientResponse>>> getAllPatients() {
        List<PatientResponse> patients = patientService.getAllPatients();

        return ResponseEntity.ok(
                ApiResponse.<List<PatientResponse>>builder()
                        .status(200)
                        .message("Lấy danh sách bệnh nhân thành công")
                        .data(patients)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientRequest request
    ) {
        PatientResponse patient = patientService.updatePatient(id, request);

        return ResponseEntity.ok(
                ApiResponse.<PatientResponse>builder()
                        .status(200)
                        .message("Cập nhật bệnh nhân thành công")
                        .data(patient)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .status(200)
                        .message("Xóa bệnh nhân thành công")
                        .data(null)
                        .build()
        );
    }
}