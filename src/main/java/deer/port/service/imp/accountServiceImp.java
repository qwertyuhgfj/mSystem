package deer.port.service.imp;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import deer.port.dataclass.RegisterDto;
import deer.port.dataclass.Result;
import deer.port.dataclass.User;
import deer.port.mapper.accountMapper;
import deer.port.service.accountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
@Slf4j
@Service
public class accountServiceImp implements accountService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private accountMapper  accountMapper ;
    @Autowired
    private JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String fromEmail;
    @Override
    public String register(User message) {
        accountMapper.addUser(message);
        System.out.println(message);
        return message.toString();
    }

    @Override
    public User addUser(User user) {
        return null;
    }
    @Override
    public User queryUser(String username) {
        return accountMapper.queryByUsername(username);
    }

    @Override
    public User queryUserPart(String username) {
        return accountMapper.queryUserPart(username);
    }

    @Override
    public List<User> queryAll() {
        return accountMapper.queryAll();
    }

    @Override
    public void updateStatus(int id,int status) {
        accountMapper.updateStatus(id,status);
    }

    @Override
    public String deleteAccount(String username) {
        accountMapper.deleteAccount(username);
        return "delete"+username+"success";
    }
    @Override
    public String updateAccount(User user) {
        accountMapper.updateAccount(user.getUsername(),passwordEncoder.encode(user.getPassword()),user.getNickname(),user.getEmail(),user.getRole(), user.getId());
        return "update message success";
    }


    @Override
    public User queryStatusById(int id) {
        return accountMapper.queryStatusById(id);
    }

    private final Cache<String, String> codeCache = Caffeine.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES) // ✨ 关键：写入 5 分钟后自动过期
            .maximumSize(10_000)
            .build();

    public Result<String> saveCode(String email) {
        // 1. 校验邮箱格式（简单校验）
        if (!StringUtils.hasText(email) || !email.contains("@")) {
            return Result.error( "请输入正确的邮箱地址");
        }

        // 2. 生成 6 位安全随机数 (使用 SecureRandom)
        SecureRandom sr = new SecureRandom();
        // 保证一定是 6 位，不足前面补 0
        String code = String.format("%06d", sr.nextInt(1000000));

        try {
            codeCache.put(email, code);

            // 4. 执行发送逻辑
            sendVerificationCode(email, code);

            // 5. 返回成功信息，但【不要】返回 code 本身
            return Result.success("验证码已发送至您的邮箱，请查收");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error( "邮件发送失败，请稍后再试");
        }
    }

    // 3. 校验验证码
    public boolean checkCode(String email, String inputCode) {
        String cachedCode = codeCache.getIfPresent(email);
        return cachedCode != null && cachedCode.equals(inputCode);
    }

    @Override
    public User queryUserById(Long id) {
        return accountMapper.queryUserById(id);
    }

    public void sendVerificationCode(String toEmail,String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        log.info("发送验证码：{}", toEmail);
        message.setSubject("【鹿港指挥部】安全验证"); //
        message.setText("舰员您好，您的操作验证码为：" + code + "，请在 5 分钟内使用。");
        mailSender.send(message);
    }


}
