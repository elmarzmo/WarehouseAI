
package com.warehouseai.packing.service;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.ActorType;
import com.warehouseai.packing.enums.HumanReviewAction;
import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.enums.VerificationResult;
import com.warehouseai.packing.repository.PackingSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HumanReviewService {

    private final PackingSessionRepository packingSessionRepository;
    private final PackingEventService packingEventService;

    public PackingSession reviewPacking(
            String sessionId,
            String productId,
            Integer confirmedQuantity,
            HumanReviewAction action) {

        PackingSession session = packingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Packing session not found: " + sessionId));

        if (session.getStatus() != PackingSessionStatus.NEEDS_HUMAN_CHECK) {
            throw new IllegalStateException(
                    "Session must require human review");
        }

        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }

        if (confirmedQuantity == null || confirmedQuantity < 0) {
            throw new IllegalArgumentException(
                    "Confirmed quantity must be zero or greater");
        }

        if (action == null) {
            throw new IllegalArgumentException("Review action is required");
        }

        PackingItem item = session.getItems().stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found in order: " + productId));

        item.setHumanConfirmedQuantity(confirmedQuantity);

        if (action == HumanReviewAction.CONFIRMED_CORRECT) {

            item.setObservedQuantity(confirmedQuantity);

        } else if (action == HumanReviewAction.CORRECTED_ORDER) {

            item.setExpectedQuantity(confirmedQuantity);
            item.setObservedQuantity(confirmedQuantity);

        } else if (action == HumanReviewAction.ESCALATED) {

            session.getVerification().setFinalResult(
                    VerificationResult.ESCALATED);

            session.getVerification().setFinalVerifiedAt(
                    LocalDateTime.now());

            session.setStatus(PackingSessionStatus.ESCALATED);

            return packingSessionRepository.save(session);
        }

        boolean allItemsMatch = true;

        for (PackingItem packingItem : session.getItems()) {

            if (packingItem.getExpectedQuantity() == null
                    || packingItem.getObservedQuantity() == null
                    || !packingItem.getExpectedQuantity()
                            .equals(packingItem.getObservedQuantity())) {

                allItemsMatch = false;
                break;
            }
        }

        if (allItemsMatch) {

            session.getVerification().setFinalResult(
                    VerificationResult.HUMAN_CONFIRMED);

            session.setStatus(PackingSessionStatus.VERIFIED);

        } else {

            session.getVerification().setFinalResult(
                    VerificationResult.DISCREPANCY);

            session.setStatus(
                    PackingSessionStatus.NEEDS_HUMAN_CHECK);
        }

        session.getVerification().setFinalVerifiedAt(
                LocalDateTime.now());

       PackingSession savedSession =
                packingSessionRepository.save(session);

        packingEventService.recordEvent(
                savedSession,
                "HUMAN_REVIEW",
                ActorType.SYSTEM,
                "Human review completed",
                Map.of(
                        "productId", productId,
                        "confirmedQuantity", confirmedQuantity,
                        "action", action.name(),
                        "finalResult",
                        savedSession.getVerification().getFinalResult().name(),
                        "status", savedSession.getStatus().name()
                ));

        return savedSession;
}
}
