
package com.warehouseai.packing.document;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.warehouseai.packing.enums.ActorType;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "packing_events")
public class PackingEvent {

    @Id
    private String id;

    private String sessionId;

    private String stationId;

    private String eventType;

    private ActorType actorType;

    private String actorId;

    private String description;

    private Map<String, Object> details;

    private LocalDateTime createdAt;
}
