package ec.edu.espe.gualotuna_examen_gestion_academico.repository;

import ec.edu.espe.gualotuna_examen_gestion_academico.model.RoomReservation;

public interface ReservationRepository {
    RoomReservation sav(RoomReservation roomReservation);
    boolean existsByRoomCodeAndStatus(String roomCode, String status);
}
