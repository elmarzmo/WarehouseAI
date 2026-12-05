
package com.warehouseai.packing.document;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "packing_stations")
public class PackingStation {

    @Id
    private String id;

    @Indexed(unique = true)
    private String stationCode;

    private String name;

    private String location;

    private boolean active = true;

    private LocalDateTime createdAt = LocalDateTime.now();
}
