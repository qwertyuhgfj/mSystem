package deer.port.service;

import deer.port.dataclass.UserVictor;

import java.util.List;

public interface messageService {
    List<UserVictor> queryVictor();

    List<UserVictor> queryPart(int num);

    void updateVictorCount(UserVictor userVictor);


}
