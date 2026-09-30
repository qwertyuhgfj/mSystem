package deer.port.mapper;
import deer.port.dataclass.UserContribute;
import deer.port.dataclass.UserVictor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface contributeMapper {
    @Select("SELECT id, nickname, username, contribute FROM user ORDER BY contribute DESC;")
    List<UserContribute> queryContribute();
    @Select("SELECT id, nickname, username, contribute FROM user ORDER BY contribute DESC LIMIT #{num};")
    List<UserContribute> queryPartContribute(int num);
    @Update("UPDATE user SET contribute=#{contribute} WHERE id=#{id}")
    void updateContribute(Long id, int contribute);
}
