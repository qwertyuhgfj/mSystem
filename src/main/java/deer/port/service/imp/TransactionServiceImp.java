package deer.port.service.imp;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import deer.port.dataclass.TransactionDTO;
import deer.port.mapper.transactionMapper;
import deer.port.service.transactionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;
@Slf4j
@Service
public class TransactionServiceImp implements transactionService {
    @Autowired
    private transactionMapper transactionMapper;
    @Override
    public PageInfo<TransactionDTO> getTransactionList(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<TransactionDTO> list = transactionMapper.selectAll();
        return new PageInfo<>(list);
    }
    @Override
    public void addNewTransaction(TransactionDTO transaction) {
        try {
            int count = transactionMapper.queryTransactionCount(transaction.getPublisher());
            log.info("交易数量:{}", count);
            if (count<=3)  {
                transactionMapper.insertTransaction(transaction);
                transactionMapper.TransactionCountPP(transaction.getPublisher());
                log.info("添加成功");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<TransactionDTO> queryTransactionById(Long id) {
        try {
            return transactionMapper.queryTransactionById(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updatateTransactionById(TransactionDTO transactionDTO) {
        try {
            transactionMapper.updateTransaction(transactionDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void deleteTransactionById(Long id) {
        try {
            transactionMapper.deleteTransaction(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int queryTransactionCount(Spring publisher) {
        return 0;
    }

    @Override
    public int queryTransactionCount(String publisher) {
        return transactionMapper.queryTransactionCount(publisher);
    }


}
