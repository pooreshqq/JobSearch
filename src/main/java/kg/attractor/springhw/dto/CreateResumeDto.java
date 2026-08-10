package kg.attractor.springhw.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.pl.NIP;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateResumeDto {

    @NotNull(message = "ID соискателя должно быть пустым")
    private int applicantId;

    @NotNull(message = "Заголовок резюме не должно быть пустым")
    private String name;

    private int categoryId;

    private double salary;

    private boolean isActive;

    @NotNull(message = "Дата создания резюме не должно быть пустым")
    @PastOrPresent(message = "Дата создания не может быть в будущем")
    private LocalDateTime createdDate;

    @PastOrPresent(message = "Дата обновления не может быть в будущем")
    private LocalDateTime updateTime;
}
