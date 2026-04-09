package com.example.demo2.dto;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Subjects")
@Data
@NoArgsConstructor
public class SubjectsDto implements Comparable<SubjectsDto>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    @Column(name = "stu_id")
    private Integer stu_id;
    @Column(name = "subComb_code")
    private String subjectCode;
    @Column(name = "stream")
    private String Stream;


    @Override
    public int compareTo(SubjectsDto o) {
        return this.getStream().compareTo(o.getStream());
    }
}
