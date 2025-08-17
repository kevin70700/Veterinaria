package co.edu.uniquindio.poo.veterinaria1.model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Propietario de mascotas. */
public class Propietario extends Persona {
    private final String idDocumento;
    private String direccion;
    private final List<Mascota> mascotas = new ArrayList<>();

    public Propietario(String nombre, String apellido, String telefono, String correo,
                       String idDocumento, String direccion) {
        super(nombre, apellido, telefono, correo);
        this.idDocumento = idDocumento;
        this.direccion = direccion;
    }

    public String getIdDocumento() { return idDocumento; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    /** Vincula una mascota a este propietario. */
    void addMascota(Mascota m) {
        if (!mascotas.contains(m)) mascotas.add(m);
    }

    public List<Mascota> getMascotas() {
        return Collections.unmodifiableList(mascotas);
    }

    @Override
    public String toString() {
        return "Propietario{" + getNombreCompleto() + ", id=" + idDocumento + "}";
    }
}