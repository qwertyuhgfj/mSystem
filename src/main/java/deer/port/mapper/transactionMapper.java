package deer.port.mapper;

import deer.port.dataclass.TransactionDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface transactionMapper {
//    @Select("SELECT * FROM `transaction` ORDER BY id DESC LIMIT #{limit} OFFSET #{offset}")
//    List<TransactionDTO> selectPage(@Param("offset") int offset, @Param("limit") int limit);
    @Select("SELECT * FROM `transaction` ORDER BY id DESC")
    List<TransactionDTO> selectAll();
    @Insert("INSERT INTO transaction (content, amount, time, publisher, contact_id, contact) VALUES (#{content}, #{amount}, #{time}, #{publisher}, #{contactId},#{contact})")
    void insertTransaction(TransactionDTO transactionDTO);
    @Update("UPDATE transaction SET content = #{content}, amount = #{amount}, time = #{time}, publisher = #{publisher}, contact_id = #{contactId}, contact = #{contact} WHERE id = #{id}")
    void updateTransaction(TransactionDTO transactionDTO);
    @Delete("DELETE FROM transaction WHERE id = #{id}")
    void deleteTransaction(Long id);
    @Select("SELECT * FROM transaction WHERE id")
    List<TransactionDTO> queryTransactionById(Long id);
    @Update("UPDATE user SET transactionCount = transactionCount + 1 WHERE publisher = #{publisher} AND TransactionCount < 3;")
    int queryTransactionCount(String publisher);
    @Update("UPDATE user SET transactionCount = transactionCount + 1 WHERE publisher = #{publisher}")
    void TransactionCountPP(String publisher);
}
