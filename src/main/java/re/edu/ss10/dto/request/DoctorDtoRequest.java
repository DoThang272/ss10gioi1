package re.edu.ss10.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorDtoRequest {
    @NotBlank(message = "Tên bác sĩ không được để trống")
    private String fullName;

    @NotBlank(message = "Chuyên khoa không được để trống")
    private String specialization;

    private int age;

    @NotBlank(message = "Email không được để trống")
    private String email;

    @NotBlank(message = "Số điện thoại không được để trống")
    private String phoneNumber;


}
