package deer.port.service.imp;

import deer.port.dataclass.UserVictor;
import deer.port.mapper.victorMapper;
import deer.port.service.messageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class messageServiceImp implements messageService {
    @Autowired
    private victorMapper victorMapper;
    @Override
    public List<UserVictor> queryVictor() {
        return victorMapper.queryVictor();
    }

    @Override
    public List<UserVictor> queryPart(int num) {
        return victorMapper.queryPart(num);
    }

    @Override
    public void updateVictorCount(UserVictor userVictor) {
        victorMapper.updateVictor(userVictor.getId(), userVictor.getVictory());

    }
}
