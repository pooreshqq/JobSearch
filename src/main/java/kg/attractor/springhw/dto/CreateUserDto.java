package kg.attractor.springhw.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateUserDto {

    @NotBlank(message = "Имя пользователя не должно быть пустым")
    private String name;

    @NotBlank(message = "Фамилия пользователя не должно быть пустым")
    private String surname;

    @Min(
            value = 18,
            message = "Ваш возраст должен быть не менее 18 лет"
    )
    private Integer age;

    @NotBlank(message = "Почта должна быть указана")
    @Email(message = "Неверный формат почты")
    private String email;

    @NotBlank(message = "Номер телефона должен быть указан")
    private String phoneNumber;

    private String avatar;

    @NotNull(message = "Тип пользователя должен быть указан")
    private Integer userTypeId;

    @NotBlank(message = "Пароль должен быть указан")
    @Size(
            min = 5,
            max = 24,
            message = "Пароль по длине должен быть от 5 до 24 символов"
    )
    @Pattern(
            regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[a-zA-Z]).+$",
            message = "Пароль должен содержать цифры, большие и маленькие буквы"
    )
    private String password;
}
