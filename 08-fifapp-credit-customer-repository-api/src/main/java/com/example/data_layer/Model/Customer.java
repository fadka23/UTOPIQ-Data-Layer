package com.example.data_layer.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Customer{
    private Long id;
    private String fullName;
    private String identityNumber;
    private String phoneNumber;
}