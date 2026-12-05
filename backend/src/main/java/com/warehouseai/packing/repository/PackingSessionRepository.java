
package com.warehouseai.packing.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.warehouseai.packing.document.PackingSession;

public interface PackingSessionRepository
        extends MongoRepository<PackingSession, String> {

    List<PackingSession> findByStationId(String stationId);

    List<PackingSession> findByAssociateId(String associateId);

    List<PackingSession> findByWmsOrderId(String wmsOrderId);
}
