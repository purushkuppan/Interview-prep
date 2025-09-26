package com.purush.jpaLearning.entity;

import jakarta.persistence.*;
import lombok.*;

@Embeddable
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@AttributeOverrides({
        @AttributeOverride(name = "name", column = @Column(name = "guardian_name")),
        @AttributeOverride(name = "mobile", column = @Column(name = "guardian_mobile")),
        @AttributeOverride(name = "emailId", column = @Column(name = "guardian_email_id"))
})
public class Guardian {

    private String name;
    private String mobile;
    private String emailId;

}
