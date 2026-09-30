package deer.port.dataclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDTO {
    private Long id;
    private String content;
    private String amount;
    private String time;
    private String publisher;
    private String contact;
    private int contactId;
}
