package com.adarsh.mongodb_playground.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    @Id
    private String id;
    private String orderNumber;
    private String totalAmount;
    private LocalDateTime orderdate;
}
