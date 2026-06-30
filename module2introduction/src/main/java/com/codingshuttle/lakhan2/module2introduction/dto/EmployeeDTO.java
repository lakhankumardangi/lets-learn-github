package com.codingshuttle.lakhan2.module2introduction.dto;

import com.codingshuttle.lakhan2.module2introduction.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    private Long id;
    @NotNull(message = "required  field in Employee :name")
    @NotEmpty(message = " name of employee is cannot empty")
    @NotBlank(message = " name should not be blank")
    @Size(min = 3, max = 50,message = " number of character in name should be in range 3-50")
    private String name;

    @NotBlank(message = " EMAIL of employee should not be blank")
    @Email(message = " email should be valid email")
    private String email;

    @Max(value = 60, message = " age canot be greater than 60")
    @Min(value = 18, message = " age canot be less than 18")
    private  Integer age;

    @JsonProperty("isActive")
    @AssertTrue(message = "employe should be active ")
    private Boolean isActive;

    @NotNull
    @Positive(message = " salary of employee should be positive")
    private Integer salary;

    @NotBlank(message = " role of employee should not be blank")
//    @Pattern(regexp ="^(ADMIN|USER)$",message = "Role of employee can be USER or ADMIN ")
    @EmployeeRoleValidation
    private String role; // admin , user

    @PastOrPresent(message = "date of joining should be past date or present date")
    private LocalDate dateOfJoining;

}
