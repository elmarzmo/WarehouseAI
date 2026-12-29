
package com.warehouseai.packing.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.ActorType;
import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.repository.PackingSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ToteIdentificationService {

    private final PackingSessionRepository packingSessionRepository;

    private final OrderLookupService orderLookupService;
    private final PackingEventService packingEventService;

    public PackingSession identifyTote(String sessionId, String toteBarcode) {

        if (toteBarcode == null || toteBarcode.isBlank()) {
            throw new IllegalArgumentException("Tote barcode is required");
        }

        PackingSession session = packingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Packing session not found: " + sessionId));

        List<PackingItem> items =
                orderLookupService.findItemsByToteBarcode(toteBarcode.trim());

        session.setToteBarcode(toteBarcode.trim());
        session.setItems(items);
        session.setStatus(PackingSessionStatus.ORDER_LOADED);

        PackingSession savedSession =
        packingSessionRepository.save(session);

        packingEventService.recordEvent(
                savedSession,
                "TOTE_IDENTIFIED",
                ActorType.SYSTEM,
                "Tote identified and order loaded",
                Map.of(
                        "toteBarcode", savedSession.getToteBarcode(),
                        "itemsLoaded", savedSession.getItems().size()
                ));

        return savedSession;
    }
}
