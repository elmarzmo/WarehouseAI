
package com.warehouseai.packing.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.warehouseai.packing.document.PackingStation;

public interface PackingStationRepository
        extends MongoRepository<PackingStation, String> {

    Optional<PackingStation> findByStationCode(String stationCode);

    boolean existsByStationCode(String stationCode);
}
