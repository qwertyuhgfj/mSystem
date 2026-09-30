package deer.port.dataclass;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.time.LocalDateTime;


@Data
@TableName("user") // 指定对应的数据库表名
public class User {
    @TableId(type = IdType.AUTO) // 标注主键，且为自增模式
    private Long id;
    private String username;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String nickname;
    private String email;
    private String role;
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    @TableLogic
    private Integer isDeleted;
    private Integer contribute;
    private Integer count;
    private Integer victory;
    private Integer transactionCount;
}
