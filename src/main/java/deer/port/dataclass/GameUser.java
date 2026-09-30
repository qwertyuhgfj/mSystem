package deer.port.dataclass;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GameUser {
    public String username;
    public String moniker;
    public String photoPath;
    public String enlisted;
    public String location;
    public String orgName;
    public String orgPhotoPath;
    public String position;

}
