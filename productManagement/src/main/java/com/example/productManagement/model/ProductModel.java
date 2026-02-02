package com.example.productManagement.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Product")
public class ProductModel {

    @Id
    private String id;   // MongoDB auto-generated
    @NotBlank(message = "enter name")
    private String name;
    private int price;
    private String stock;

}
