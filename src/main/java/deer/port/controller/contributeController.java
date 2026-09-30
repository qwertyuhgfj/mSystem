package deer.port.controller;

import deer.port.dataclass.Result;
import deer.port.dataclass.UserContribute;
import deer.port.service.contributeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class contributeController {
    @Autowired
    private contributeService contributeService;
    @RequestMapping("/queryAllContributeCount")
    public Result<List<UserContribute>> queryVictor() {
        log.info("calling Api queryContribute");
        return Result.success(contributeService.queryContribute());
    }
    @RequestMapping("/queryContributePart/{num}")
    public Result<List<UserContribute>> queryPart(@PathVariable int num) {
        log.info("calling Api queryPartContribute");
        return Result.success(contributeService.queryPartContribute(num));
    }
    @RequestMapping("/updateContributeCount")
    public Result<String> updateVictorCount(@RequestBody UserContribute userContribute) {
        log.info("calling Api updateContributeCount");
        contributeService.updateContribute(userContribute.getId(), userContribute.getContribute());
        return Result.success("更新成功");
    }
}
