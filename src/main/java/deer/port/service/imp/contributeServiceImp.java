package deer.port.service.imp;

import deer.port.dataclass.UserContribute;
import deer.port.mapper.contributeMapper;
import deer.port.service.contributeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class contributeServiceImp implements contributeService {
    @Autowired
    private contributeMapper contributeMapper;

    @Override
    public List<UserContribute> queryContribute() {
        return contributeMapper.queryContribute();
    }

    @Override
    public List<UserContribute> queryPartContribute(int num) {
        return contributeMapper.queryPartContribute(num);
    }

    @Override
    public void updateContribute(Long id, int contribute) {
        contributeMapper.updateContribute(id, contribute);
    }
}
