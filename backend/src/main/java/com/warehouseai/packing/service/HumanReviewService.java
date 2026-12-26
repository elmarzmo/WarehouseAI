
package com.warehouseai.packing.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.HumanReviewAction;
import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.enums.VerificationResult;
import com.warehouseai.packing.repository.PackingSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HumanReviewService {

    private final PackingSessionRepository packingSessionRepository;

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

        PackingItem item = session.getItems().stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found in order: " + productId));

        item.setHumanConfirmedQuantity(confirmedQuantity);

        if (action == HumanReviewAction.CONFIRMED_CORRECT) {

            item.setObservedQuantity(confirmedQuantity);

            session.getVerification().setFinalResult(
                    VerificationResult.HUMAN_CONFIRMED);

            session.setStatus(PackingSessionStatus.VERIFIED);

        } else if (action == HumanReviewAction.CORRECTED_ORDER) {

            item.setObservedQuantity(confirmedQuantity);

            session.getVerification().setFinalResult(
                    VerificationResult.HUMAN_CONFIRMED);

            session.setStatus(PackingSessionStatus.VERIFIED);

        } else if (action == HumanReviewAction.ESCALATED) {

            session.getVerification().setFinalResult(
                    VerificationResult.ESCALATED);

            session.setStatus(PackingSessionStatus.ESCALATED);

        }

        session.getVerification().setFinalVerifiedAt(LocalDateTime.now());

        return packingSessionRepository.save(session);
    }
}
