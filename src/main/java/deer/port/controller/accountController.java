package deer.port.controller;

import deer.port.components.jwtUtils;
import deer.port.dataclass.*;
import deer.port.service.accountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
public class accountController {
    @Autowired
    private accountService accountService;
    @Autowired
    private jwtUtils jwtUtils;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @RequestMapping("/queryAccount")
    public List<User> queryAccount() {
        return accountService.queryAll();
    }
    @RequestMapping("/updateStatus/{id}")
    public Result<String> updateStatus(@PathVariable Integer id) {
        log.info("调用updateStatus");
        User user = accountService.queryStatusById(id);
        accountService.updateStatus(id,user.getStatus()== 1?0:1);
        String returnMsg = user.getStatus()== 1? "封禁":"解封";
        return Result.success("将Username"+user.getUsername()+"的status更新为"+returnMsg);
    }
    @RequestMapping("/deleteAccount/{Username}")
    public Result<String> DeleteAccount(@PathVariable String Username){
        log.info("calling Api deleteAccount");
        User queryUser= accountService.queryUser(Username);
        try {
            if (queryUser == null){
                log.info("delete fail");
                return Result.error("Delete User where is null");
            }else{
                accountService.deleteAccount(Username);
                log.info("delete{}success", Username);
                return Result.success("delete"+Username+"success");
            }
        } catch (Exception e) {
            return Result.error(String.valueOf(e));
        }
    }
    @RequestMapping("/updateAccount")
    public Result<String> UpdateAccount(@RequestBody User newUser){
        log.info("calling Api updateAccount");
        try {
            if (StringUtils.hasText(newUser.getUsername())){
                log.info("update{}", newUser);
                User user = accountService.queryUser(newUser.getUsername());
                user.setUsername(ifequal(user.getUsername(),newUser.getUsername()));
                user.setNickname(ifequal(user.getNickname(),newUser.getNickname()));
                user.setEmail(ifequal(user.getEmail(),newUser.getEmail()));
                user.setRole(ifequal(user.getRole(),newUser.getRole()));
                if (StringUtils.hasText(newUser.getPassword()) &&!passwordEncoder.matches(user.getPassword(),newUser.getPassword())){
                    user.setPassword(newUser.getPassword());}
                log.info("newUser{}", user);
                accountService.updateAccount(user);
                return Result.success("Success: update account success");
            }else {
                return Result.error("Error: User in requestBody is null");
            }
        }catch (Exception e){
            log.info(String.valueOf(e));
            return Result.error(String.valueOf(e));
        }
    }
    public String ifequal(String a, String b){
        if (StringUtils.hasText(b) && !a.equals(b)){
            return b;
        }else if (a.equals(b)){
            return a;
        }
        return a;
    }
    @RequestMapping("/queryUsername/{username}")
    public Result<User> queryUsername(@PathVariable String username) {
        log.info("calling Api queryUsername");
        User user = accountService.queryUserPart(username);
        return Result.success(user);
    }
    @RequestMapping("/sendCode")
    public Result<String> sendCode(@RequestBody EmailDto email) {
        log.info("calling Api sendCode");
        return accountService.saveCode(email.getEmail());
    }
    @RequestMapping("/userUpdataAccount")
    public Result<String> userUpdataAccount(@RequestBody VerifyUpdateUser NewUser) {
        log.info("calling Api userUpdataAccount");
        log.info("NewUser{}", NewUser);
        log.info("verifyCode{}", accountService.checkCode(NewUser.getEmail(), NewUser.getVerifyCode()));
        try {
            if (accountService.checkCode(NewUser.getEmail(), NewUser.getVerifyCode())) {
                log.info("verifyCode success");
                User user = accountService.queryUserById(NewUser.getId());
                if (user.getEmail().isEmpty()) {
                    user.setEmail(NewUser.getEmail());
                }
                user.setUsername(ifequal(user.getUsername(), NewUser.getUsername()));
                user.setNickname(ifequal(user.getNickname(), NewUser.getNickname()));
                user.setPassword(ifequal(user.getPassword(), NewUser.getPassword()));
                return Result.success("Message of user has updated success");
            }
        }catch (Exception e){
            log.info(String.valueOf(e));
        }
        return Result.error("updating user failed");
    }
}
