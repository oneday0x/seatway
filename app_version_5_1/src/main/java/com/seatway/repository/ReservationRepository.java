package com.seatway.repository;

import com.seatway.domain.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {

    Optional<ReservationEntity> findByCode(String code);

    List<ReservationEntity> findByCodeIn(Collection<String> codes);

    boolean existsByCode(String code);

    /** The booking saved with this (simulated) payment, if any: a payment can belong to one booking only. */
    Optional<ReservationEntity> findByPaymentReference(String paymentReference);

    /** Seats already taken on one train on one day (every confirmed leg uses one seat). */
    @Query("select count(l) from ReservationLegEntity l "
            + "where l.runId = :runId and l.reservation.travelDate = :date and l.reservation.status = :status")
    long countSeats(@Param("runId") Long runId, @Param("date") LocalDate date, @Param("status") String status);

    /** Version 5.1: the seats taken on one train on one day, as rows of [carriage, seat number]. */
    @Query("select l.carriage, l.seatNo from ReservationLegEntity l "
            + "where l.runId = :runId and l.reservation.travelDate = :date and l.reservation.status = :status "
            + "and l.seatNo is not null")
    List<Object[]> takenSeats(@Param("runId") Long runId, @Param("date") LocalDate date,
                              @Param("status") String status);
}
