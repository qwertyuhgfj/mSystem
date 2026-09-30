package deer.port.mapper;
import deer.port.dataclass.RegisterDto;
import deer.port.dataclass.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface accountMapper {
    @Insert("insert into user(username,password,nickname,email,role,status,contribute,count,victory) values(#{username},#{password},#{nickname},#{email},#{role},#{status},#{contribute},#{count},#{victory})")
    void addUser(User user);
    @Select("select * from user where username = #{username}")
    User queryByUsername(String username);
    @Select("select * from user")
    List<User> queryAll();
    @Update("update user set status = #{status} where id = #{id}")
    void updateStatus(int id, int status);
    @Select("select * from user where id = #{id}")
    User queryStatusById(int id);
    @Delete("delete from user where username =#{username}")
    int deleteAccount(String usernanme);
    @Update("update user set username = #{username},password = #{password},nickname = #{nickname},email = #{email},role = #{role} where id = #{id}")
    void updateAccount(String username, String password, String nickname, String email, String role,Long id);
    @Select("select username,nickname,email,id from user where username=#{usrname}")
    User queryUserPart(String username);
    @Select("select * from user where id = #{id}")
    User queryUserById(Long id);
}
