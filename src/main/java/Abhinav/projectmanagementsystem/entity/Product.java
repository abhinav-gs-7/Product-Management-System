package Abhinav.projectmanagementsystem.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;


@Entity
@Data
@Table(name ="productsname")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
    @NotBlank(message = "it cannot be blank")
    String name;
    String description;
    @Positive
    Double price;
    @NotNull
    Integer quantity;

}
