package co.edu.uniquindio.poo.veterinaria1.model;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

public class CentroVeterinario {
    private final String nombre;
    private final String ubicacion;

    private final Map<String, Propietario> propietariosPorId = new HashMap<>();
    private final Map<String, Mascota> mascotasPorIdVet = new HashMap<>();
    private final Map<String, Veterinario> veterinariosPorLic = new HashMap<>();

    // Citas/consultas programadas (pendientes o con resultado)
    private final List<Consulta> agenda = new ArrayList<>();

    public CentroVeterinario(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }

    // -------- Registro de entidades --------

    /**
     * Registra un propietario nuevo.
     * @throws IllegalArgumentException si ya existe el documento.
     */
    public Propietario registrarPropietario(String nombre, String apellido, String telefono, String correo,
                                            String idDocumento, String direccion) {
        if (propietariosPorId.containsKey(idDocumento)) {
            throw new IllegalArgumentException("Ya existe propietario con documento " + idDocumento);
        }
        Propietario p = new Propietario(nombre, apellido, telefono, correo, idDocumento, direccion);
        propietariosPorId.put(idDocumento, p);
        return p;
    }

    /**
     * Registra un veterinario nuevo.
     * @throws IllegalArgumentException si ya existe la licencia.
     */
    public Veterinario registrarVeterinario(String nombre, String apellido, String telefono, String correo,
                                            String numeroLicencia, Especialidad especialidad) {
        if (veterinariosPorLic.containsKey(numeroLicencia)) {
            throw new IllegalArgumentException("Ya existe veterinario con licencia " + numeroLicencia);
        }
        Veterinario v = new Veterinario(nombre, apellido, telefono, correo, numeroLicencia, especialidad);
        veterinariosPorLic.put(numeroLicencia, v);
        return v;
    }

    /**
     * Registra una mascota y la asocia a su propietario.
     * @throws NoSuchElementException si no existe el propietario.
     * @throws IllegalArgumentException si ya existe ID veterinaria.
     */
    public Mascota registrarMascota(String nombre, Especie especie, String raza, int edad,
                                    String idVeterinaria, String idPropietario) {
        Propietario propietario = propietariosPorId.get(idPropietario);
        if (propietario == null) throw new NoSuchElementException("Propietario no encontrado: " + idPropietario);
        if (mascotasPorIdVet.containsKey(idVeterinaria)) {
            throw new IllegalArgumentException("Ya existe mascota con ID veterinaria " + idVeterinaria);
        }
        Mascota m = new Mascota(nombre, especie, raza, edad, idVeterinaria, propietario);
        mascotasPorIdVet.put(idVeterinaria, m);
        return m;
    }

    // -------- Agenda y consultas --------

    /**
     * Agenda una nueva consulta (cita) con motivo. El diagnóstico/tratamiento
     * puede registrarse después de la atención.
     *
     * @return la consulta agendada.
     * @throws NoSuchElementException si no existen la mascota o el veterinario.
     * @throws IllegalStateException si el veterinario ya tiene una cita a esa hora.
     */
    public Consulta agendarConsulta(LocalDate fecha, LocalTime hora, String idMascotaVet,
                                    String numeroLicenciaVet, String motivo) {
        Mascota mascota = mascotasPorIdVet.get(idMascotaVet);
        if (mascota == null) throw new NoSuchElementException("Mascota no encontrada: " + idMascotaVet);
        Veterinario vet = veterinariosPorLic.get(numeroLicenciaVet);
        if (vet == null) throw new NoSuchElementException("Veterinario no encontrado: " + numeroLicenciaVet);

        boolean ocupado = agenda.stream().anyMatch(c ->
                c.getFecha().equals(fecha) && c.getHora().equals(hora) &&
                        c.getVeterinario().equals(vet));
        if (ocupado) throw new IllegalStateException("El veterinario ya tiene una cita en ese horario.");

        Consulta consulta = new Consulta(fecha, hora, mascota, vet, motivo);
        agenda.add(consulta);
        return consulta;
    }

    /**
     * Registra la atención (diagnóstico y tratamiento) de una consulta ya agendada,
     * y la añade al historial clínico de la mascota.
     */
    public void registrarAtencion(Consulta consulta, String diagnostico, Tratamiento tratamiento) {
        consulta.registrarAtencion(diagnostico, tratamiento);
        consulta.getMascota().getHistorial().agregarConsulta(consulta);
    }

    /** Obtiene las citas/consultas de un día específico. */
    public List<Consulta> consultarCitasPorDia(LocalDate fecha) {
        return agenda.stream()
                .filter(c -> c.getFecha().equals(fecha))
                .sorted(Comparator.comparing(Consulta::getHora))
                .collect(Collectors.toList());
    }

    /** Historial clínico de una mascota por su ID veterinaria. */
    public List<Consulta> verHistorialPorMascota(String idMascotaVet) {
        Mascota m = mascotasPorIdVet.get(idMascotaVet);
        if (m == null) throw new NoSuchElementException("Mascota no encontrada: " + idMascotaVet);
        return m.getHistorial().getConsultas();
    }

    // -------- Funcionalidad propia: buscar veterinarios por especialidad --------

    /** Devuelve los veterinarios disponibles de cierta especialidad. */
    public List<Veterinario> buscarVeterinariosPorEspecialidad(Especialidad especialidad) {
        return veterinariosPorLic.values().stream()
                .filter(v -> v.getEspecialidad() == especialidad)
                .sorted(Comparator.comparing(Veterinario::getApellido).thenComparing(Veterinario::getNombre))
                .collect(Collectors.toList());
    }

    // Búsquedas auxiliares
    public Optional<Propietario> buscarPropietario(String idDocumento) {
        return Optional.ofNullable(propietariosPorId.get(idDocumento));
    }
    public Optional<Mascota> buscarMascota(String idVeterinaria) {
        return Optional.ofNullable(mascotasPorIdVet.get(idVeterinaria));
    }
    public Optional<Veterinario> buscarVeterinario(String numeroLicencia) {
        return Optional.ofNullable(veterinariosPorLic.get(numeroLicencia));
    }
}