package co.edu.uniquindio.poo.veterinaria1.model;

public class Veterinario extends Persona {
    private final String numeroLicencia;
    private Especialidad especialidad;

    public Veterinario(String nombre, String apellido, String telefono, String correo,
                       String numeroLicencia, Especialidad especialidad) {
        super(nombre, apellido, telefono, correo);
        this.numeroLicencia = numeroLicencia;
        this.especialidad = especialidad;
    }

    public String getNumeroLicencia() { return numeroLicencia; }
    public Especialidad getEspecialidad() { return especialidad; }
    public void setEspecialidad(Especialidad especialidad) { this.especialidad = especialidad; }

    @Override
    public String toString() {
        return "Vet{" + getNombreCompleto() + ", lic=" + numeroLicencia +
                ", esp=" + especialidad + "}";
    }

    @Override
    public int hashCode() { return numeroLicencia.hashCode(); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Veterinario other)) return false;
        return numeroLicencia.equals(other.numeroLicencia);
    }
}