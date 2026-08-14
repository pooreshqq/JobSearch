package kg.attractor.springhw.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateVacancyDto {
    @NotBlank(message = "Заголовок вакансии должен быть указан")
    private String name;

    private String description;

    private int categoryId;

    private double salary;

    private int expFrom;

    private int expTo;

    private boolean isActive;

    @NotNull(message = "ID автора вакансии должен быть указан")
    private int authorId;

    @NotNull(message = "Дата создания вакансии не должна быть пустой")
    @PastOrPresent(message = "Дата создания вакансии не может быть в будущем")
    private LocalDateTime createdDate;

    @PastOrPresent(message = "Дата обновления вакансии не может быть в будущем")
    private LocalDateTime updateTime;
}
