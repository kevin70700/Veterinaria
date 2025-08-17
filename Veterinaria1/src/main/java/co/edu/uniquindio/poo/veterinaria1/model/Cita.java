package co.edu.uniquindio.poo.veterinaria1.model;
import java.time.LocalDate;
import java.time.LocalTime;

public class Cita {
    private LocalDate fecha;
    private LocalTime hora;
    private Mascota mascota;
    private Veterinario veterinario;
    private String motivo;
    private EstadoCita estado;

    public Cita(LocalDate fecha, LocalTime hora, Mascota mascota, Veterinario veterinario, String motivo) {
        this.fecha = fecha;
        this.hora = hora;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.motivo = motivo;
        this.estado = EstadoCita.PROGRAMADA;
    }

    // Getters y Setters
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }

    public Veterinario getVeterinario() { return veterinario; }
    public void setVeterinario(Veterinario veterinario) { this.veterinario = veterinario; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }

    @Override
    public String toString() {
        return fecha + " " + hora + " - " + mascota.getNombre() + " con " + veterinario.getNombreCompleto();
    }
}
