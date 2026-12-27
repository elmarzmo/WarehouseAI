
package com.warehouseai.packing.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouseai.packing.document.PackingSession;
import com.warehouseai.packing.dto.request.CreatePackingSessionRequest;
import com.warehouseai.packing.dto.request.HumanReviewRequest;
import com.warehouseai.packing.dto.request.IdentifyProductRequest;
import com.warehouseai.packing.dto.request.IdentifyToteRequest;
import com.warehouseai.packing.service.HumanReviewService;
import com.warehouseai.packing.service.PackingSessionService;
import com.warehouseai.packing.service.PackingVerificationService;
import com.warehouseai.packing.service.ProductIdentificationService;
import com.warehouseai.packing.service.ToteIdentificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/packing-sessions")
@RequiredArgsConstructor
public class PackingSessionController {

    private final PackingSessionService packingSessionService;

    private final ToteIdentificationService toteIdentificationService;
    private final ProductIdentificationService productIdentificationService;
    private final PackingVerificationService packingVerificationService;
    private final HumanReviewService humanReviewService;


    @PostMapping
    public ResponseEntity<PackingSession> createSession(
            @Valid @RequestBody CreatePackingSessionRequest request) {

        PackingSession session =
                packingSessionService.createSession(request.getStationId());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(session);
    }

    @PostMapping("/{sessionId}/identify-tote")
    public ResponseEntity<PackingSession> identifyTote(
            @PathVariable String sessionId,
            @Valid @RequestBody IdentifyToteRequest request) {

        PackingSession session =
                toteIdentificationService.identifyTote(
                        sessionId,
                        request.getToteBarcode());

        return ResponseEntity.ok(session);
    }


    @PostMapping("/{sessionId}/ready-to-pack")
    public ResponseEntity<PackingSession> readyToPack(
        @PathVariable String sessionId) {

                PackingSession session =
                packingSessionService.readyToPack(sessionId); 
                return ResponseEntity.ok(session);

        }

    @PostMapping("/{sessionId}/start-packing")
        public ResponseEntity<PackingSession> startPacking(
                @PathVariable String sessionId) {

                PackingSession session =
                        packingSessionService.startPacking(sessionId);

                return ResponseEntity.ok(session);
        }

    @PostMapping("/{sessionId}/identify-product")
    public ResponseEntity<PackingSession> identifyProduct(
            @PathVariable String sessionId,
            @Valid @RequestBody IdentifyProductRequest request) {

        PackingSession session =
                productIdentificationService.recordObservedProduct(
                        sessionId,
                        request.getProductId(),
                        request.getObservedQuantity());

        return ResponseEntity.ok(session);
    }
    
   @PostMapping("/{sessionId}/verify")
        public ResponseEntity<PackingSession> verifyPacking(
                @PathVariable String sessionId) {

       
                PackingSession session =
                        packingVerificationService.verifyPacking(sessionId);

        return ResponseEntity.ok(session);

        }
   @PostMapping("/{sessionId}/human-review")
        public ResponseEntity<PackingSession> reviewPacking(
                @PathVariable String sessionId,
                @Valid @RequestBody HumanReviewRequest request) {

        PackingSession session = humanReviewService.reviewPacking(
                sessionId,
                request.getProductId(),
                request.getConfirmedQuantity(),
                request.getAction());

        return ResponseEntity.ok(session);
        }


        @GetMapping("/{sessionId}")
        public ResponseEntity<PackingSession> getSessionById(
                @PathVariable String sessionId) {

        PackingSession session =
                packingSessionService.getSessionById(sessionId);

        return ResponseEntity.ok(session);
        }


        @GetMapping("/station/{stationId}")
        public ResponseEntity<List<PackingSession>> getSessionsByStationId(
                @PathVariable String stationId) {

        List<PackingSession> sessions =
                packingSessionService.getSessionsByStationId(stationId);

        return ResponseEntity.ok(sessions);
        }


        @PostMapping("/{sessionId}/close")
        public ResponseEntity<PackingSession> closeSession(
                @PathVariable String sessionId) {

        PackingSession session =
                packingSessionService.closeSession(sessionId);

        return ResponseEntity.ok(session);
        }


}
