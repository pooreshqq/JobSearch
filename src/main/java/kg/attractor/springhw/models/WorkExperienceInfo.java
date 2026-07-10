package kg.attractor.springhw.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WorkExperienceInfo {
    private int id;
    private int years;
    private String companyName;
    private String position;
    private String responsibilities;
}
