package kg.attractor.springhw.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VacancyDto {
    @NotNull(message = "Поле ID вакансии не должно быть пустым")
    private Integer id;

    @NotBlank(message = "Поле заголовка вакансии не должно быть пустым")
    private String name;

    private String description;

    private Integer categoryId;

    private Double salary;

    private Integer expFrom;

    private Integer expTo;

    @NotNull(message = "Значение поля isActive у вакансии не должно быть null")
    private Boolean isActive;

    @NotNull(message = "Поле ID автора вакансии не должно быть пустым")
    private Integer authorId;

    @PastOrPresent(message = "Значение поля даты создания вакансии не может быть в будущем")
    private LocalDateTime createdDate;

    @PastOrPresent(message = "Значение поля обновления вакансии не может быть в будущем")
    private LocalDateTime updateTime;
}
