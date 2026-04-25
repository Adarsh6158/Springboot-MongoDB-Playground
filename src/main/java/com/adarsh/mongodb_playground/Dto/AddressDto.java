package com.adarsh.mongodb_playground.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDto {
    @Id
    private String id;
    private String street;
    private String city;
    private String country;
    private String postalcode;
}