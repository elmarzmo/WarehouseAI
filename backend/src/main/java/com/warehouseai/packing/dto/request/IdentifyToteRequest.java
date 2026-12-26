
package com.warehouseai.packing.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class IdentifyToteRequest {

    @NotBlank(message = "Tote barcode is required")
    private String toteBarcode;
}

