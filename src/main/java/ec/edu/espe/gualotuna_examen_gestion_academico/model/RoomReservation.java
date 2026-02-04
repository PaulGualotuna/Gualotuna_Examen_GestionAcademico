package ec.edu.espe.gualotuna_examen_gestion_academico.model;
import java.util.UUID;

public class RoomReservation {

    private String id;
    private String roomCode;
    private String reservedByEmail;
    private double hours;
    //(CREATED, PAID, CANCELLED)
    private String status;


    //Generar consytructor
    public RoomReservation(String roomCode, String reservedByEmail, double hours, String status) {
        this.id = UUID.randomUUID().toString();
        this.roomCode = roomCode;
        this.reservedByEmail = reservedByEmail;
        this.hours = hours;
        this.status = "CREATED";
    }

    //Generamos getters de todos

    public String getId() {
        return id;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public String getReservedByEmail() {
        return reservedByEmail;
    }

    public double getHours() {
        return hours;
    }

    public String getStatus() {
        return status;
    }
    //setters solo de estado
    public void setStatus(String status) {
        this.status = status;
    }
}
