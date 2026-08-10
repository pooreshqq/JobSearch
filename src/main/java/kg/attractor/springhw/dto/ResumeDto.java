package kg.attractor.springhw.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResumeDto {
    @NotNull(message = "Поле ID резюме не должно быть пустым")
    private Integer id;

    @NotNull(message = "Поле ID соискателя не должно быть пустым")
    private Integer applicantId;

    @NotBlank(message = "Поле заголовка резюме не должно быть пустым")
    private String name;

    private Integer categoryId;

    private Double salary;

    @NotNull(message = "Значение поля isActive у резюме не должно быть null")
    private Boolean isActive;

    @PastOrPresent(message = "Значение поля даты создания резюме не может быть в будущем")
    private LocalDateTime createdDate;

    @PastOrPresent(message = "Значение поля даты обновления резюме не может быть в будущем")
    private LocalDateTime updateTime;
}
