package deer.port.dataclass;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserContribute {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String nickname;
    private String username;
    private Integer contribute;
}
