
package com.warehouseai.packing.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.repository.PackingSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ToteIdentificationService {

    private final PackingSessionRepository packingSessionRepository;

    private final OrderLookupService orderLookupService;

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

        return packingSessionRepository.save(session);
    }
}
