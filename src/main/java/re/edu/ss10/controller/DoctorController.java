package re.edu.ss10.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.ss10.dto.request.DoctorDtoRequest;
import re.edu.ss10.dto.response.ApiResponse;
import re.edu.ss10.dto.response.DoctorDtoResponse;
import re.edu.ss10.service.impl.DoctorImplement;
import re.edu.ss10.service.itf.DoctorInterface;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor

public class DoctorController {

    private final DoctorInterface doctorInterface;


    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorDtoResponse>>> getAllDoctors(){
        List<DoctorDtoResponse> doctors = doctorInterface.getAllDoctor();

        return ResponseEntity.ok(
                ApiResponse.<List<DoctorDtoResponse>>builder()
                        .status(200)
                        .message("get all doctor success")
                        .data(doctors)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorDtoResponse>> getDoctorById(@PathVariable Long id) {
        DoctorDtoResponse doctor = doctorInterface.getDoctorById(id);

        return ResponseEntity.ok(
                ApiResponse.<DoctorDtoResponse>builder()
                        .status(200)
                        .message("Lấy thông tin bác sĩ thành công")
                        .data(doctor)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DoctorDtoResponse>> createDoctor(@Valid @RequestBody DoctorDtoRequest request) {
        DoctorDtoResponse doctor = doctorInterface.createDoctor(request);

        return new ResponseEntity<>(
                ApiResponse.<DoctorDtoResponse>builder()
                        .status(201)
                        .message("Thêm mới bác sĩ thành công")
                        .data(doctor)
                        .build(),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorDtoResponse>> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorDtoRequest request
    ) {
        DoctorDtoResponse doctor = doctorInterface.updateDoctor(id, request);

        return ResponseEntity.ok(
                ApiResponse.<DoctorDtoResponse>builder()
                        .status(200)
                        .message("Cập nhật bác sĩ thành công")
                        .data(doctor)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDoctor(@PathVariable Long id) {
        doctorInterface.deleteDoctor(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .status(200)
                        .message("Xóa bác sĩ thành công")
                        .data(null)
                        .build()
        );
    }
}
