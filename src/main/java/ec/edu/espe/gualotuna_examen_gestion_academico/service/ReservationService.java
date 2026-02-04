package ec.edu.espe.gualotuna_examen_gestion_academico.service;

import ec.edu.espe.gualotuna_examen_gestion_academico.dto.ReservationResponse;
import ec.edu.espe.gualotuna_examen_gestion_academico.repository.ReservationRepository;
import ec.edu.espe.gualotuna_examen_gestion_academico.model.RoomReservation;
import ec.edu.espe.gualotuna_examen_gestion_academico.repository.UserPolicyClient;

public class ReservationService {
    //Dependencias que se van a inyectar por el constructor
    private final ReservationRepository reservationRepository;
    private final UserPolicyClient userPolicyClient;


    //Generamos el constructor

    public ReservationService(ReservationRepository reservationRepository, UserPolicyClient userPolicyClient) {
        this.reservationRepository = reservationRepository;
        this.userPolicyClient = userPolicyClient;
    }



    public ReservationResponse createReservation(String roomCode, String email, int hours){
        //roomCode no puede ser nulo ni vacío.
        if(roomCode == null || roomCode.isEmpty()){
            throw new IllegalArgumentException("Room code cannot be null or empty");
        }
        //email debe tener un formato válido.
        if(email == null || !email.contains("@")){
            throw new IllegalArgumentException("Email format is invalid");
        }
        //hours debe ser mayor a 0 y menor o igual a 8.
        if(hours <= 0 || hours > 8){
            throw new IllegalArgumentException("Hours must be greater than 0 and less than or equal to 8");
        }
        //No se puede crear una reserva si la sala ya se encuentra reservada.
        if(reservationRepository.existsByRoomCodeAndStatus(roomCode, "CREATED")){
            throw new IllegalStateException("Room is already reserved");
        }
        //No se permite crear reservas para usuarios bloqueados por políticas institucionales.
        if(!userPolicyClient.hasActivePolicy(email)){
            throw new IllegalStateException("User is blocked by institutional policies");
        }
        //verificacion del servicio externo usando el UserPolicyClient
        if(!userPolicyClient.hasActivePolicy(email)){
            throw new IllegalStateException("User is blocked by institutional policies");
        }

        //Geenerar uan orden mediante el modelo
        RoomReservation roomReservation = new RoomReservation(roomCode, email, hours, "CREATED");

        //Guardar la orden mediante el repositorio
        RoomReservation savedReservation = reservationRepository.sav(roomReservation);

        //Generar codigo de confirmacion mediante el servicio externo
        String confirmationMessage = "Reservation created successfully";

        //Devolver la respuesta mediante el DTO
        return new ReservationResponse (savedReservation.getId(), confirmationMessage);
    }

}
