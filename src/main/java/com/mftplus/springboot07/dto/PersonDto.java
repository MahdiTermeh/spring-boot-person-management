package com.mftplus.springboot07.dto;


import com.mftplus.springboot07.entity.MarriageStatus;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;



@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PersonDto {
    @NotBlank(
            message = "name Can't be empty"
    )
    @Size(min = 2, max = 30, message = "name must be between 2 and 30 characters")
    private String name;

    @NotBlank(
            message = "family Can't be empty"
    )
    @Size(min=2, max=30, message = "family must be between 2 and 30 characters")
    private String family;

    @NotNull(
            message = " birth_date Can't be empty"
    )
    @Past(message = "birth date must be past date")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthDate;

    @NotNull(
            message = "marriage_status Can't be empty "
    )
    private MarriageStatus marriageStatus;
}
