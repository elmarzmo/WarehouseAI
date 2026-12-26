
package com.warehouseai.packing.dto.request;

import com.warehouseai.packing.enums.HumanReviewAction;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class HumanReviewRequest {

    @NotBlank(message = "Product ID is required")
    private String productId;

    @NotNull(message = "Confirmed quantity is required")
    @Min(value = 0, message = "Confirmed quantity cannot be negative")
    private Integer confirmedQuantity;

    @NotNull(message = "Review action is required")
    private HumanReviewAction action;
}
