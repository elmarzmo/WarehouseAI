
package com.warehouseai.packing.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.warehouseai.packing.document.PackingEvent;

public interface PackingEventRepository
        extends MongoRepository<PackingEvent, String> {

    List<PackingEvent> findBySessionIdOrderByCreatedAtAsc(String sessionId);

    List<PackingEvent> findByStationIdOrderByCreatedAtAsc(String stationId);
}
