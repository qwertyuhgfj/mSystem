package deer.port.service;
import com.github.pagehelper.PageInfo;
import deer.port.dataclass.TransactionDTO;

import javax.swing.*;
import java.util.List;


public interface transactionService {
    PageInfo<TransactionDTO> getTransactionList(int pageNum, int pageSize);

    void addNewTransaction(TransactionDTO transactionDTO);

    List<TransactionDTO> queryTransactionById(Long id);

    void updatateTransactionById(TransactionDTO transactionDTO);

    void deleteTransactionById(Long id);

    int queryTransactionCount(Spring publisher);

    int queryTransactionCount(String publisher);
}