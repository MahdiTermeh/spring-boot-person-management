package com.mftplus.springboot07.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "persons")

@Getter
@Setter
@ToString
@NoArgsConstructor
@SuperBuilder
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name",length = 30,nullable = false)
    private String name;

    @Column(name = "family", length = 30, nullable = false)
    private String family;

    @Column(name="birth_date", nullable = false)
    private LocalDate birthDate;

    @Enumerated(value = EnumType.STRING)
    @Column(name="marriage_status",length = 10, nullable = false)
    private MarriageStatus marriageStatus;

    public Person(String name, String family, LocalDate birthDate, MarriageStatus marriageStatus) {
        this.name = name;
        this.family = family;
        this.birthDate = birthDate;
        this.marriageStatus = marriageStatus;
    }

    public void update(Long id, String name, String family, LocalDate birthDate, MarriageStatus marriageStatus){
        this.id = id;
        this.name = name;
        this.family = family;
        this.birthDate = birthDate;
        this.marriageStatus = marriageStatus;

    }
}
