package ec.edu.espe.gualotuna_examen_gestion_academico.service;

import ec.edu.espe.gualotuna_examen_gestion_academico.dto.ReservationResponse;
import ec.edu.espe.gualotuna_examen_gestion_academico.model.RoomReservation;
import ec.edu.espe.gualotuna_examen_gestion_academico.repository.UserPolicyClient;
import ec.edu.espe.gualotuna_examen_gestion_academico.repository.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ReservationServiceTest {

    // Dependencias mockeadas
    private ReservationRepository reservationRepository;
    private UserPolicyClient userPolicyClient;

    // Clase a probar
    private ReservationService reservationService;

    @BeforeEach
    void setUp() {
        // Arrange (común)
        reservationRepository = mock(ReservationRepository.class);
        userPolicyClient = mock(UserPolicyClient.class);

        reservationService = new ReservationService(
                reservationRepository,
                userPolicyClient
        );
    }

    // Creación exitosa de una reserva
    @Test
    void testCreateReservation_Successful() {
        // Arrange
        String roomCode = "A101";
        String email = "paul@espe.edu.ec";
        int hours = 4;

        when(reservationRepository.existsByRoomCodeAndStatus(roomCode, "CREATED"))
                .thenReturn(false);
        when(userPolicyClient.hasActivePolicy(email))
                .thenReturn(true);
        when(reservationRepository.sav(any(RoomReservation.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        ReservationResponse response =
                reservationService.createReservation(roomCode, email, hours);

        // Assert
        assertNotNull(response);
        assertEquals(
                "Reservation created successfully",
                response.getConfirmationMessage()
        );

        InOrder inOrder = inOrder(reservationRepository, userPolicyClient);
        inOrder.verify(reservationRepository)
                .existsByRoomCodeAndStatus(roomCode, "CREATED");
        inOrder.verify(reservationRepository)
                .sav(any(RoomReservation.class));
    }

    // Error por correo electrónico inválido
    @Test
    void testCreateReservation_InvalidEmail() {
        // Arrange
        String roomCode = "A101";
        String email = "paulespe.edu.ec"; // inválido
        int hours = 4;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> reservationService.createReservation(roomCode, email, hours)
        );

        assertEquals(
                "Email format is invalid",
                exception.getMessage()
        );

        verifyNoInteractions(reservationRepository, userPolicyClient);
    }

    // Error por número de horas fuera del rango permitido
    @Test
    void testCreateReservation_HoursOutOfRange() {
        // Arrange
        String roomCode = "A101";
        String email = "paul@espe.edu.ec";
        int hours = 10; // fuera del rango

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> reservationService.createReservation(roomCode, email, hours)
        );

        assertEquals(
                "Hours must be greater than 0 and less than or equal to 8",
                exception.getMessage()
        );

        verifyNoInteractions(reservationRepository, userPolicyClient);
    }

    // Error cuando la sala ya se encuentra reservada
    @Test
    void testCreateReservation_RoomAlreadyReserved() {
        // Arrange
        String roomCode = "A101";
        String email = "paul@espe.edu.ec";
        int hours = 4;

        when(reservationRepository.existsByRoomCodeAndStatus(roomCode, "CREATED"))
                .thenReturn(true);

        // Act & Assert
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> reservationService.createReservation(roomCode, email, hours)
        );

        assertEquals(
                "Room is already reserved",
                exception.getMessage()
        );

        verify(reservationRepository)
                .existsByRoomCodeAndStatus(roomCode, "CREATED");
        verifyNoInteractions(userPolicyClient);
        verify(reservationRepository, never())
                .sav(any());
    }
    //ESTO ES UN CAMBIO
    //PARA PROBAR EL GIT

}
