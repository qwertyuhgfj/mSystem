package deer.port.controller;

import deer.port.dataclass.Result;
import deer.port.dataclass.UserVictor;
import deer.port.service.messageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
public class victorCountController {
    @Autowired
    private messageService messageService;
    @RequestMapping("/queryAllVictorCount")
    public Result<List<UserVictor>> queryVictor() {
        log.info("calling Api queryVictor");
        return Result.success(messageService.queryVictor());
    }
    @RequestMapping("/queryPart/{num}")
    public Result<List<UserVictor>> queryPart(@PathVariable int num) {
        log.info("calling Api queryPart");
        return Result.success(messageService.queryPart(num));
    }
    @RequestMapping("/updateVictorCount")
    public Result<String> updateVictorCount(@RequestBody UserVictor userVictor) {
        log.info("calling Api updateVictorCount");
        messageService.updateVictorCount(userVictor);
        return Result.success("更新成功");
    }





}
