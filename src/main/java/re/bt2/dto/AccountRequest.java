package re.bt2.dto;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequest {

    @NotNull
    private Long userId;

    @NotNull
    @Min(0)
    private Double balance;
}
