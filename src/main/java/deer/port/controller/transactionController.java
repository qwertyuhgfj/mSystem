package deer.port.controller;
import com.github.pagehelper.PageInfo;
import deer.port.dataclass.PageSizeDto;
import deer.port.dataclass.Result;
import deer.port.dataclass.TransactionDTO;
import deer.port.service.transactionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@RestController
@Slf4j
public class transactionController {
    @Autowired
    private transactionService transactionService;
    @RequestMapping("/addnewtransaction")
    public Result<String> AddNewTransaction(@RequestBody TransactionDTO transactionDTO) {
        log.info("calling Api AddNewTransaction");
        try {
            transactionService.addNewTransaction(transactionDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return Result.success("AddNewTransaction");
    }
    @RequestMapping("/deletetransaction")
    public Result<String> DeleteTransaction(@RequestBody TransactionDTO transactionDTO) {
        log.info("calling Api DeleteTransaction, id:{}", transactionDTO.getId());
        try {
            transactionService.deleteTransactionById(transactionDTO.getId());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return Result.success("DeleteTransaction");
    }

    @RequestMapping("/updatetransaction")
    public Result<String> UpdateTransaction(@RequestBody TransactionDTO transactionDTO) {
        log.info("calling Api UpdateTransaction, id:{}", transactionDTO.getId());
        try {
            transactionDTO.setTime(new Date().toString());
            transactionService.updatateTransactionById(transactionDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return Result.success("UpdateTransaction");
    }

    @RequestMapping("/QueryTransaction")
    public String QueryTransaction() {
        return "QueryTransaction";
    }

    @RequestMapping("/queryAllTransaction")
    public Result<PageInfo<TransactionDTO>> QueryAllTransaction(@RequestBody PageSizeDto pageSizeDto) {
        log.info("calling Api QueryAllTransaction");
        try {
            PageInfo<TransactionDTO> list = transactionService.getTransactionList(pageSizeDto.getPageNum(), pageSizeDto.getPageSize());
            log.info("list:{}", list);
            return Result.success(list);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
