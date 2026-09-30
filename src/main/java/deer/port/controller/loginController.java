package deer.port.controller;
import deer.port.components.jwtUtils;
import deer.port.dataclass.Account;
import deer.port.dataclass.RegisterDto;
import deer.port.dataclass.Result;
import deer.port.dataclass.User;
import deer.port.service.accountService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
public class loginController {
    @Autowired
    private accountService accountService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private jwtUtils jwtUtils;
    @PostMapping("/userlogin")
    public Result<String> userLogin(@RequestBody Account account) {
        log.info("{}calling login",account);
        String username = account.getUsername();
        String password = account.getPassword();
        if (StringUtils.hasText(username) && StringUtils.hasText(password)) {
            User queryAccount = accountService.queryUser(username);
            log.info(String.valueOf(queryAccount));
            if (!StringUtils.hasText(queryAccount.toString())){
                return Result.error("账号或密码有误");
            }
            if (queryAccount.getStatus() == 0){return Result.error("用户被封禁");}
            if(passwordEncoder.matches(password, queryAccount.getPassword())){
                return Result.loginSuccess(jwtUtils.createToken(queryAccount.getUsername(),queryAccount.getRole()),queryAccount.getRole());
            }
            return Result.error("账号或密码有误");
        }
        return Result.error("用户输入为空");
    }
    @RequestMapping("/register")
    public Result<String> register(@RequestBody RegisterDto registerDto) {
        log.info("调用register");
        if (StringUtils.hasText(registerDto.getUsername()) && StringUtils.hasText(registerDto.getPassword()) && StringUtils.hasText(registerDto.getNickname())) {
            User isUser = accountService.queryUser(registerDto.getUsername());
            if (isUser == null ) {
                User user = new User();
                user.setUsername(registerDto.getUsername());
                user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
                user.setNickname(registerDto.getNickname());
                user.setEmail(registerDto.getEmail());
                user.setRole("user");
                user.setStatus(1);
                user.setIsDeleted(0);
                user.setContribute(0);
                user.setCount(0);
                user.setVictory(0);
                accountService.register(user);
                log.info("new add user content is {}", user);
                return Result.success("注册成功");
            }
            return Result.error("用户已存在");
        };
        return Result.error("输入不能为空");
    }
    @RequestMapping("/token")
    public Result<String> testToken(@RequestBody String token) {
        try {
            Claims claims = jwtUtils.parseToken(token);
            return Result.success("token有效");
        }catch (ExpiredJwtException e){
            return Result.tokenError("token已过期");
        }catch (Exception e){
            return Result.tokenError("token无效");
        }
    }
}
