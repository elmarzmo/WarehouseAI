
package com.warehouseai.packing.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.dto.request.CreatePackingSessionRequest;
import com.warehouseai.packing.service.PackingSessionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/packing-sessions")
@RequiredArgsConstructor
public class PackingSessionController {

    private final PackingSessionService packingSessionService;

    @PostMapping
    public ResponseEntity<PackingSession> createSession(
            @Valid @RequestBody CreatePackingSessionRequest request) {

        PackingSession session =
                packingSessionService.createSession(request.getStationId());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(session);
    }
}
