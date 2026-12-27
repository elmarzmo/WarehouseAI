
package com.warehouseai.packing.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.PackingSessionStatus;
import com.warehouseai.packing.repository.PackingSessionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PackingSessionService {

    private final PackingSessionRepository packingSessionRepository;

    public PackingSession createSession(String stationId) {

        if (stationId == null || stationId.isBlank()) {
            throw new IllegalArgumentException("Station ID is required");
        }

        PackingSession session = new PackingSession();

        session.setStationId(stationId.trim());
        session.setStatus(PackingSessionStatus.WAITING_FOR_TOTE);
        session.setItems(new ArrayList<>());
        session.setStartedAt(LocalDateTime.now());

        return packingSessionRepository.save(session);
    }

    public PackingSession readyToPack(String sessionId) {

    PackingSession session = packingSessionRepository.findById(sessionId)
            .orElseThrow(() -> new IllegalArgumentException(
                    "Packing session not found: " + sessionId));

    if (session.getStatus() != PackingSessionStatus.ORDER_LOADED) {
        throw new IllegalStateException(
                "Session must have an order loaded before packing");
    }

    session.setStatus(PackingSessionStatus.READY_TO_PACK);

    return packingSessionRepository.save(session);
    }


    public PackingSession startPacking(String sessionId) {

    
        PackingSession session = packingSessionRepository.findById(sessionId)
        .orElseThrow(() -> new IllegalArgumentException( 
                               "Packing session not found: " + sessionId));

        if (session.getStatus() != PackingSessionStatus.READY_TO_PACK) {
                throw new IllegalStateException(
                        "Session must be READY_TO_PACK before packing starts");
            }

            session.setStatus(PackingSessionStatus.PACKING);

            return packingSessionRepository.save(session);
    }


    public PackingSession getSessionById(String sessionId) {

        return packingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Packing session not found: " + sessionId));
    }


    public List<PackingSession> getSessionsByStationId(String stationId) {

        if (stationId == null || stationId.isBlank()) {
            throw new IllegalArgumentException("Station ID is required");
        }

        return packingSessionRepository.findByStationId(stationId.trim());
    }



    public PackingSession closeSession(String sessionId) {

        PackingSession session = packingSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Packing session not found: " + sessionId));

        if (session.getStatus() != PackingSessionStatus.VERIFIED
                && session.getStatus() != PackingSessionStatus.ESCALATED) {

            throw new IllegalStateException(
                    "Session must be VERIFIED or ESCALATED before closing");
        }

        session.setStatus(PackingSessionStatus.SESSION_CLOSED);
        session.setClosedAt(LocalDateTime.now());

        return packingSessionRepository.save(session);
    }




}
