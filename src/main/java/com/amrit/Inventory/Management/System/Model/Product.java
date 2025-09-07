package com.amrit.Inventory.Management.System.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    @NotBlank(message = "Product Code is required")
    private String productCode;

    @NotBlank(message = "Product name is required")
    private String name;

    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity must be greater than or equal to zero")
    private Integer quantity;

    private String status = "ACTIVE";

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "created_by_user_id", referencedColumnName = "id")
    private User createdBy;

}
