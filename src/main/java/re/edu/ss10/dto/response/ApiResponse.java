package re.edu.ss10.dto.response;


import lombok.*;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Builder
public class ApiResponse<T>{
    private int status;
    private String message;
    private T data;
}
