package deer.port.dataclass;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VerifyUpdateUser {
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String email;
    private String verifyCode;
}
