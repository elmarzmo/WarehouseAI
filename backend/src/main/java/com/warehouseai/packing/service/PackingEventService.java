
package com.warehouseai.packing.service;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.warehouseai.packing.document.PackingEvent;
import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.enums.ActorType;
import com.warehouseai.packing.repository.PackingEventRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PackingEventService {

    private final PackingEventRepository packingEventRepository;

    public PackingEvent recordEvent(
            PackingSession session,
            String eventType,
            ActorType actorType,
            String description,
            Map<String, Object> details) {

        PackingEvent event = new PackingEvent();

        event.setSessionId(session.getId());
        event.setStationId(session.getStationId());
        event.setEventType(eventType);
        event.setActorType(actorType);
        event.setDescription(description);
        event.setDetails(details);
        event.setCreatedAt(LocalDateTime.now());

        return packingEventRepository.save(event);
    }
}
