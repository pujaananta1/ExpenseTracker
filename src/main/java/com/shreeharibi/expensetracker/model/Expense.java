package com.shreeharibi.expensetracker.model;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;


@Entity
@Table(name = "expense")
@Schema(description = "class representing the expense")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Expense {
    @Schema(description = "Name of the item", example = "Shoes", requiredMode = RequiredMode.REQUIRED)
    @NotEmpty(message = "Expense name cannot be empty")
    private String name;

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
//    id is auto generated
    private Long expenseId;

    @Schema(description = "Category ID, use category end points to find out suitable one", example = "1", requiredMode = RequiredMode.REQUIRED)
    private Long categoryId;

    @Min(1)
    @Schema(description = "Amount of the item", example = "70", requiredMode = RequiredMode.REQUIRED)
    private Double amount;

    @PastOrPresent
    @Schema(description = "Date format YYYY-MM-DD", example = "2021-07-31", requiredMode = RequiredMode.NOT_REQUIRED)
    private LocalDate creationDate;

    @Schema(description = "Additional information", example = "Nike running shoes", requiredMode = RequiredMode.NOT_REQUIRED)
    @Size(max = 500)
    private String comments;
}
