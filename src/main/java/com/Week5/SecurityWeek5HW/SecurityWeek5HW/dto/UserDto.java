package com.Week5.SecurityWeek5HW.SecurityWeek5HW.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Data
@Getter
@Setter
public class UserDto {

    private Long id;

    private String name;

    private String email;

}
