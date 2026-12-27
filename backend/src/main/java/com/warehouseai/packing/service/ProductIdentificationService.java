
package com.warehouseai.packing.service;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.IdentificationStatus;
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

        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }

        if (observedQuantity == null || observedQuantity < 0) {
            throw new IllegalArgumentException(
                    "Observed quantity must be zero or greater");
        }

        PackingItem item = session.getItems().stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .orElse(null);

        if (item != null) {

            item.setObservedQuantity(observedQuantity);
            item.setIdentificationStatus(IdentificationStatus.IDENTIFIED);

        } else {

            PackingItem unexpectedItem = new PackingItem();

            unexpectedItem.setProductId(productId);
            unexpectedItem.setProductName("Unidentified product");
            unexpectedItem.setExpectedQuantity(0);
            unexpectedItem.setObservedQuantity(observedQuantity);
            unexpectedItem.setIdentificationStatus(
                    IdentificationStatus.UNIDENTIFIED);

            session.getItems().add(unexpectedItem);
        }

        return packingSessionRepository.save(session);
    }
}
