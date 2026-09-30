package deer.port.dataclass;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// 统一响应结构
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Result<T> {
    private Integer code;    // 状态码，如 400 代表参数错误，200 代表成功
    private String msg;      // 提示信息
    private T data;          // 实际数据
    private String role;
    private String token;
    private List<UserVictor> victoryCount;
    private List<UserContribute> contribute;
    
    // 静态快捷方法
    public static Result<String> error(String data) {
        Result r = new Result();
        r.code = 400; 
        r.data = data;
        return r;
    }
    public static Result<String> success(String data) {
        Result r = new Result();
        r.code = 200;
        r.data = data;
        return r;
    }

    public static <T> Result<T> success(T data) {
        Result<T> r = new Result<>();
        r.code = 200;
        r.data = data;
        return r;
    }
    public static <T> Result<T> error(T data) {
        Result<T> r = new Result<>();
        r.code = 200;
        r.data = data;
        return r;
    }

    public static Result<String> tokenError(String data) {
        Result r = new Result();
        r.code = 401;
        r.data = data;
        return r;
    }
    public static Result<String> loginSuccess(String data, String role) {
        Result r = new Result();
        r.role = role;
        r.code = 200;
        r.data = data;
        return r;
    }
}