package com.seatway.core;

import java.math.BigDecimal;
import java.util.List;

/**
 * JSON shapes exchanged between the browser and the server (REST API).
 * Times are sent as "HH:mm" and dates as "yyyy-MM-dd" so the front end can show them directly.
 */
public final class Api {

    private Api() {
    }

    public record StationDto(String id, String name) {
    }

    /**
     * One ticket card on the "Połączenia" screen (V2): a direct train, or a journey with one or two changes.
     * runId and departurePlatform belong to the first train; legs lists every train of the journey.
     */
    public record ConnectionDto(long runId, String runName,
                                String fromId, String fromName, String toId, String toName,
                                String departure, String arrival, int durationMinutes,
                                String departurePlatform, BigDecimal price, boolean seniorPrice,
                                int seatsLeft, boolean stopPossible, List<String> via,
                                int changes, List<LegDto> legs) {
    }

    /** A change of trains: at this station the traveller continues on this train. */
    public record ChangeDto(String stationId, Long runId) {
    }

    /** One postcard on the "Zobacz coś po drodze?" screen (V3). */
    public record StopOptionDto(PlaceDto place, String stationName,
                                String arriveAtStop, String nextDeparture, String nextPlatform,
                                long nextRunId, String nextRunName,
                                int minutesAvailable, String finalArrival, BigDecimal totalPrice) {
    }

    /** Place details (V4) and the place inside a postcard. */
    public record PlaceDto(long id, String stationId, String stationName, String name,
                           String shortDescription, String longDescription, String image,
                           int visitMinutes, int walkMeters, int walkMinutes,
                           boolean stepFree, boolean toilet, boolean benches,
                           String openingHours, String entryPrice, String lastChecked) {
    }

    /** What the browser sends after the (simulated) payment to save the reservation. */
    public record ReservationRequest(Long runId, String from, String to, String date, Boolean senior,
                                     Long placeId, Long nextRunId,
                                     String passengerName, String bookingFor, String contact,
                                     String paymentReference, List<ChangeDto> changes) {
    }

    /** Simulated payment: method (CARD, BLIK or TRANSFER) and the amount to "charge". */
    public record PaymentRequest(String method, BigDecimal amount) {
    }

    /** Result of a simulated payment; the reference is needed to save the reservation. */
    public record PaymentDto(String reference, String method, BigDecimal amount, String status, String paidAt) {
    }

    public record LegDto(int seq, long runId, String runName, String fromId, String fromName,
                         String toId, String toName, String departure, String arrival,
                         String platform, BigDecimal price) {
    }

    /** A stored reservation, as shown on V8, V9 and V10. */
    public record ReservationDto(String code, String status, String passengerName, String bookingFor,
                                 String contact, String date, boolean senior, BigDecimal totalPrice,
                                 String fromName, String toName,
                                 Long placeId, String placeName, String placeStationName, Integer minutesAtStop,
                                 boolean canCancel, boolean canRemoveStop, String createdAt,
                                 List<LegDto> legs,
                                 String paymentMethod, String paymentReference, String paidAt) {
    }

    /** Error body: a plain-language message the interface can show next to the problem. */
    public record ErrorDto(String message, String field) {
    }
}
