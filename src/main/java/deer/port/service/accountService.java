package deer.port.service;
import com.github.benmanes.caffeine.cache.Cache;
import deer.port.dataclass.RegisterDto;
import deer.port.dataclass.Result;
import deer.port.dataclass.User;

import java.util.List;

public interface accountService {
    String register(User user);

    User addUser(User user);

    User queryUser(String username);

    User queryUserPart(String username);

    List<User> queryAll();

    User queryStatusById(int id);

    void updateStatus(int id,int status);

    String deleteAccount(String username);

    String updateAccount(User user);

    Result<String> saveCode(String email);

    boolean checkCode(String email, String inputCode);

    User queryUserById(Long id);
}
