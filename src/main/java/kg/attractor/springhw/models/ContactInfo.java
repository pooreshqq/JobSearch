package kg.attractor.springhw.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ContactInfo {
    private int id;
    private int typeId;
    private int resumeId;
    private String value;

}
