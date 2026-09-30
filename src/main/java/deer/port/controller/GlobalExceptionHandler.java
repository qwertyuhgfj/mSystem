package deer.port.controller;

import deer.port.dataclass.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 专门捕获所有的 Exception 异常
    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        // 打印错误日志，方便你调试
        e.printStackTrace();
        // 统一返回 error 格式给前端，前端就不会看到 500 报错页面了
        return Result.error("鹿港指挥部提示：系统内部错误，请检查网络或稍后再试。详情：" + e.getMessage());
    }
}