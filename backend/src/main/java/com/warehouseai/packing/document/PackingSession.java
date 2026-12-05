
package com.warehouseai.packing.document;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.enums.VerificationResult;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor
@Document(collection = "packing_sessions")
public class PackingSession {

    @Id
    private String id;

    private String stationId;

    private String associateId;

    private String toteBarcode;

    private String wmsOrderId;

    private PackingSessionStatus status;

    private List<PackingItem> items;

    private Verification verification;

    private LocalDateTime startedAt;

    private LocalDateTime closedAt;
}
