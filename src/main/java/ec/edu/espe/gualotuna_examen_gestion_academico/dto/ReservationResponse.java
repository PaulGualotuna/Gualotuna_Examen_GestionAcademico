package ec.edu.espe.gualotuna_examen_gestion_academico.dto;

public class ReservationResponse {
    private String RoomReservationid;
    private String confirmationMessage;

    public ReservationResponse(String roomReservationid, String confirmationMessage) {
        RoomReservationid = roomReservationid;
        this.confirmationMessage = confirmationMessage;
    }

    public String getRoomReservationid() {
        return RoomReservationid;
    }

    public String getConfirmationMessage() {
        return confirmationMessage;
    }
}
