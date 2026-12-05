
package com.warehouseai.packing.document;

import java.time.LocalDateTime;

import com.warehouseai.packing.enums.VerificationResult;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Verification {

    private VerificationResult automatedResult;

    private VerificationResult finalResult;

    private String finalVerifiedBy;

    private LocalDateTime finalVerifiedAt;
}
