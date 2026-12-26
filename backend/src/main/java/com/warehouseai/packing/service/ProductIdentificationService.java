
package com.warehouseai.packing.service;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.repository.PackingSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductIdentificationService {

    private final PackingSessionRepository packingSessionRepository;

    public PackingSession recordObservedProduct(
            String sessionId,
            String productId,
            Integer observedQuantity) {

        PackingSession session = packingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Packing session not found: " + sessionId));

        if (session.getStatus() != PackingSessionStatus.PACKING) {
            throw new IllegalStateException(
                    "Session must be PACKING to record observed products");
        }

        PackingItem item = session.getItems().stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found in expected order: " + productId));

        item.setObservedQuantity(observedQuantity);

        return packingSessionRepository.save(session);
    }
}
