package co.edu.uniquindio.poo.veterinaria1.Controller;

import co.edu.uniquindio.poo.veterinaria1.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class AppController {

    private final CentroVeterinario centro;

    public AppController() {
        this.centro = new CentroVeterinario("Centro Vet UQ", "Armenia");
    }

    public CentroVeterinario getCentro() {
        return centro;
    }


    /** Registra un propietario y lo retorna. */
    public Propietario registrarPropietario(String nombre, String apellido, String tel, String correo,
                                            String idDoc, String direccion) {
        return centro.registrarPropietario(nombre, apellido, tel, correo, idDoc, direccion);
    }

    /** Registra un veterinario y lo retorna. */
    public Veterinario registrarVeterinario(String nombre, String apellido, String tel, String correo,
                                            String licencia, Especialidad esp) {
        return centro.registrarVeterinario(nombre, apellido, tel, correo, licencia, esp);
    }

    /** Registra una mascota y la retorna. */
    public Mascota registrarMascota(String nombre, Especie especie, String raza, int edad,
                                    String idVet, String idPropietario) {
        return centro.registrarMascota(nombre, especie, raza, edad, idVet, idPropietario);
    }

    // --------- Agenda ---------

    /** Agenda una consulta. Lanza excepciones si faltan entidades o hay choque de horario. */
    public Consulta agendarConsulta(LocalDate fecha, LocalTime hora, String idMascotaVet,
                                    String licenciaVet, String motivo) {
        return centro.agendarConsulta(fecha, hora, idMascotaVet, licenciaVet, motivo);
    }

    /** Registra atención de una consulta (diagnóstico y tratamiento). */
    public void registrarAtencion(Consulta c, String diagnostico, Tratamiento t) {
        centro.registrarAtencion(c, diagnostico, t);
    }

    // --------- Consultas ---------

    public List<Consulta> citasPorDia(LocalDate fecha) {
        return centro.consultarCitasPorDia(fecha);
    }

    public List<Consulta> historialPorMascota(String idVet) {
        return centro.verHistorialPorMascota(idVet);
    }

    public List<Veterinario> buscarVetsPorEspecialidad(Especialidad esp) {
        return centro.buscarVeterinariosPorEspecialidad(esp);
    }

    // --------- Búsquedas auxiliares ---------

    public Optional<Mascota> buscarMascota(String idVet) {
        return centro.buscarMascota(idVet);
    }

    public Optional<Veterinario> buscarVeterinario(String lic) {
        return centro.buscarVeterinario(lic);
    }

    public Optional<Propietario> buscarPropietario(String idDoc) {
        return centro.buscarPropietario(idDoc);
    }
}