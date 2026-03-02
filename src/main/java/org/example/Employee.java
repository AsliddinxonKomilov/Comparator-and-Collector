package org.example;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    private String full_name;
    private String user_name;
    private int age;
    private String title;
    private String country;
    private String phone_number;
}
