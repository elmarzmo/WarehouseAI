
package com.warehouseai.packing.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingItem;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.document.Verification;
import com.warehouseai.packing.enums.ActorType;
import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.enums.VerificationResult;
import com.warehouseai.packing.repository.PackingSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PackingVerificationService {

    private final PackingSessionRepository packingSessionRepository;
    private final PackingEventService packingEventService;

    public PackingSession verifyPacking(String sessionId) {

        PackingSession session = packingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Packing session not found: " + sessionId));

        if (session.getStatus() != PackingSessionStatus.PACKING) {
            throw new IllegalStateException(
                    "Session must be PACKING before verification");
        }

        boolean hasDiscrepancy = false;

        for (PackingItem item : session.getItems()) {

            if (item.getObservedQuantity() == null) {
                throw new IllegalStateException(
                        "Observed quantity is missing for product: "
                                + item.getProductId());
            }

            if (!item.getExpectedQuantity()
                    .equals(item.getObservedQuantity())) {

                hasDiscrepancy = true;
            }
        }

        Verification verification = new Verification();

        if (hasDiscrepancy) {
            verification.setAutomatedResult(
                    VerificationResult.DISCREPANCY);

            verification.setFinalResult(
                    VerificationResult.DISCREPANCY);

            session.setStatus(
                    PackingSessionStatus.NEEDS_HUMAN_CHECK);

        } else {
            verification.setAutomatedResult(
                    VerificationResult.MATCH);

            verification.setFinalResult(
                    VerificationResult.MATCH);

            session.setStatus(
                    PackingSessionStatus.VERIFIED);
        }

        session.setVerification(verification);

        PackingSession savedSession =
                packingSessionRepository.save(session);

        packingEventService.recordEvent(
                savedSession,
                "PACKING_VERIFIED",
                ActorType.SYSTEM,
                "Automated packing verification completed",
                Map.of(
                        "automatedResult",
                        savedSession.getVerification().getAutomatedResult().name(),
                        "finalResult",
                        savedSession.getVerification().getFinalResult().name(),
                        "status",
                        savedSession.getStatus().name()
                ));

        return savedSession;
    }
}
