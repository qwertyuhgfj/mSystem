package deer.port.mapper;
import deer.port.dataclass.UserVictor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;

@Mapper
public interface victorMapper {
    @Select("SELECT id, nickname, username, victory FROM user ORDER BY victory DESC;")
    List<UserVictor> queryVictor();
    @Select("SELECT id, nickname, username, victory FROM user ORDER BY victory DESC LIMIT #{num};")
    List<UserVictor> queryPart(int num);
    @Update("UPDATE user SET victory=#{victory} WHERE id=#{id}")
    void updateVictor(Long id, int victory);

}
