package co.edu.uniquindio.poo.veterinaria1.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Consulta {
    private final LocalDate fecha;
    private final LocalTime hora;
    private final Mascota mascota;
    private final Veterinario veterinario;
    private String motivo;
    private String diagnostico;       // puede definirse después
    private Tratamiento tratamiento;  // puede definirse después

    public Consulta(LocalDate fecha, LocalTime hora, Mascota mascota, Veterinario veterinario, String motivo) {
        this.fecha = fecha;
        this.hora = hora;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.motivo = motivo;
    }

    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
    public Mascota getMascota() { return mascota; }
    public Veterinario getVeterinario() { return veterinario; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public String getDiagnostico() { return diagnostico; }
    public Tratamiento getTratamiento() { return tratamiento; }

    /** Registra el resultado de la consulta (diagnóstico y tratamiento). */
    public void registrarAtencion(String diagnostico, Tratamiento tratamiento) {
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
    }

    @Override
    public String toString() {
        return "Consulta[" + fecha + " " + hora + ", " + mascota.getNombre() +
                " con " + veterinario.getNombreCompleto() + ", motivo=" + motivo + "]";
    }
}