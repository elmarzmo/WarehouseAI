package com.warehouseai.packing.enums;


public enum PackingSessionStatus {
    WAITING_FOR_TOTE,
    TOTE_DETECTED,
    ORDER_LOADED,
    READY_TO_PACK,
    PACKING,
    VERIFYING,
    NEEDS_HUMAN_CHECK,
    HUMAN_REVIEW,
    ESCALATED,
    VERIFIED,
    SESSION_CLOSED,
    INCOMPLETE
}