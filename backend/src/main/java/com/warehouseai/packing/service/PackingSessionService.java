
package com.warehouseai.packing.service;

import java.time.LocalDateTime;
import java.util.ArrayList;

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
}
