package kg.attractor.springhw.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    @NotNull(message = "Поле ID пользователя не должно быть пустым")
    private Integer id;

    @NotNull(message = "Поле имени пользователя не должно быть пустым")
    private String name;

    @NotBlank(message = "Поле фамилии пользователя не должно быть пустым")
    private String surname;

    private Integer age;

    @Email
    @NotBlank(message = "Поле электронной почты не должно быть пустым")
    private String email;

    @NotBlank(message = "Поле номера телефона не должно быть пустым")
    private String phoneNumber;

    private String avatar;

    @NotNull(message = "Поле ID типа пользователя не должно быть пустым")
    private Integer userTypeId;

    @NotBlank(message = "Поле пароля пользователя не должно быть пустым")
    private String password;
}
