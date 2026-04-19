package re.edu.ss10.dto.response;


import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorDtoResponse {
    private Long id;
    private String fullName;
    private String specialization;
    private int age;
    private String email;
    private String phoneNumber;
}
