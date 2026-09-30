package deer.port.service;

import deer.port.dataclass.UserContribute;

import java.util.List;

public interface contributeService {
    List<UserContribute> queryContribute();
    List<UserContribute> queryPartContribute(int num);
    void updateContribute(Long id, int contribute);
}
