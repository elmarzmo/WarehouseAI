
package com.warehouseai.packing.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class IdentifyProductRequest {

    @NotBlank(message = "Product ID is required")
    private String productId;

    @NotNull(message = "Observed quantity is required")
    @Min(value = 0, message = "Observed quantity cannot be negative")
    private Integer observedQuantity;
}
