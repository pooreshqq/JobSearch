package kg.attractor.springhw.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Message {
    private Integer id;
    private LocalDateTime timestamp;
    private String content;
    private Integer respondedApplicants;
}
