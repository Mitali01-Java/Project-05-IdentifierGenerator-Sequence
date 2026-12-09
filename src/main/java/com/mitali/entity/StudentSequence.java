package com.mitali.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@SequenceGenerator(
        name = "student-seq-gen",
        sequenceName = "stud_seq",
        initialValue = 1,
        allocationSize = 1)
public class StudentSequence {
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "student-seq-gen"
    )
    private Integer sid;
    private String sname;
    private Integer age;
}
