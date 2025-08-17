package co.edu.uniquindio.poo.veterinaria1.model;

public class Mascota {
    private String nombre;
    private Especie especie;
    private String raza;
    private int edad;
    private final String identificacionVeterinaria;
    private final Propietario propietario;
    private final Historial historial = new Historial();

    public Mascota(String nombre, Especie especie, String raza, int edad,
                   String identificacionVeterinaria, Propietario propietario) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.identificacionVeterinaria = identificacionVeterinaria;
        this.propietario = propietario;
        propietario.addMascota(this);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Especie getEspecie() { return especie; }
    public void setEspecie(Especie especie) { this.especie = especie; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getIdentificacionVeterinaria() { return identificacionVeterinaria; }
    public Propietario getPropietario() { return propietario; }
    public Historial getHistorial() { return historial; }

    @Override
    public String toString() {
        return nombre + " (" + especie + ", idVet=" + identificacionVeterinaria + ")";
    }

    @Override
    public int hashCode() { return identificacionVeterinaria.hashCode(); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Mascota other)) return false;
        return identificacionVeterinaria.equals(other.identificacionVeterinaria);
    }
}
