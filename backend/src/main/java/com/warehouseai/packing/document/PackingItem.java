
package com.warehouseai.packing.document;

import com.warehouseai.packing.enums.IdentificationStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PackingItem {

    private String productId;

    private String productName;

    private Integer expectedQuantity;

    private Integer observedQuantity;

    private Integer humanConfirmedQuantity;

    private IdentificationStatus identificationStatus;
}
