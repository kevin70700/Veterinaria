package co.edu.uniquindio.poo.veterinaria1.model;

public class PersonalApoyo extends Persona {
    private final String identificacionApoyo;

    public PersonalApoyo(String nombre, String apellido, String telefono, String correo,
                         String identificacionApoyo) {
        super(nombre, apellido, telefono, correo);
        this.identificacionApoyo = identificacionApoyo;
    }

    public String getIdentificacionApoyo() { return identificacionApoyo; }
}
