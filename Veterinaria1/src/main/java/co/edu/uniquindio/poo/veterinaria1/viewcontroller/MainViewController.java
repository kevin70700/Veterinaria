package co.edu.uniquindio.poo.veterinaria1.viewcontroller;

import co.edu.uniquindio.poo.veterinaria1.Controller.AppController;
import co.edu.uniquindio.poo.veterinaria1.model.*;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Controlador del FXML principal: maneja eventos y delega en AppController. */
public class MainViewController {

    // --------- Dependencias ----------
    private final AppController app = new AppController();

    // --------- Controles: Propietario ----------
    @FXML private TextField txtPropNombre, txtPropApellido, txtPropTel, txtPropCorreo, txtPropDoc, txtPropDir;
    @FXML private Button btnGuardarProp;

    // --------- Controles: Veterinario ----------
    @FXML private TextField txtVetNombre, txtVetApellido, txtVetTel, txtVetCorreo, txtVetLic;
    @FXML private ChoiceBox<Especialidad> cbVetEsp;
    @FXML private Button btnGuardarVet;

    // --------- Controles: Mascota ----------
    @FXML private TextField txtMascNombre, txtMascRaza, txtMascEdad, txtMascIdVet, txtMascIdProp;
    @FXML private ChoiceBox<Especie> cbMascEspecie;
    @FXML private Button btnGuardarMasc;

    // --------- Controles: Agendar ----------
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtHora; // formato HH:mm
    @FXML private TextField txtIdMascotaAgendar, txtLicVetAgendar, txtMotivo;
    @FXML private Button btnAgendar;

    // --------- Controles: Registrar Atención (opcional rápido) ----------
    @FXML private TextField txtDiag, txtMed, txtCant, txtDosis;
    @FXML private Button btnRegistrarAtencion;
    @FXML private ListView<Consulta> listCitasDia;

    // --------- Controles: Historial ----------
    @FXML private TextField txtIdMascHist;
    @FXML private Button btnBuscarHist;
    @FXML private ListView<Consulta> listHistorial;

    // --------- Controles: Citas por día ----------
    @FXML private DatePicker dpCitasDia;
    @FXML private Button btnBuscarCitasDia;
    @FXML private ListView<Consulta> listCitas;

    // --------- Controles: Buscar Vets ----------
    @FXML private ChoiceBox<Especialidad> cbBuscarEsp;
    @FXML private Button btnBuscarVets;
    @FXML private ListView<Veterinario> listVets;

    private final DateTimeFormatter HORA_FMT = DateTimeFormatter.ofPattern("HH:mm");

    // --------- Inicialización ----------
    @FXML
    private void initialize() {
        cbVetEsp.setItems(FXCollections.observableArrayList(Especialidad.values()));
        cbMascEspecie.setItems(FXCollections.observableArrayList(Especie.values()));
        cbBuscarEsp.setItems(FXCollections.observableArrayList(Especialidad.values()));

        dpFecha.setValue(LocalDate.now());
        dpCitasDia.setValue(LocalDate.now());
        txtHora.setText("09:00");

        // Listas con celdas legibles (toString ya ayuda, pero ajustamos si quieres)
        listCitas.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(Consulta c, boolean empty) {
                super.updateItem(c, empty);
                setText(empty || c == null ? null :
                        c.getFecha() + " " + c.getHora() + " - " + c.getMascota().getNombre() +
                                " (" + c.getVeterinario().getNombreCompleto() + ") - " + c.getMotivo());
            }
        });
        listHistorial.setCellFactory(listCitas.getCellFactory());
        listCitasDia.setCellFactory(listCitas.getCellFactory());
    }

    // --------- Acciones: Propietario ----------
    @FXML
    private void onGuardarPropietario() {
        app.registrarPropietario(
                txtPropNombre.getText().trim(),
                txtPropApellido.getText().trim(),
                txtPropTel.getText().trim(),
                txtPropCorreo.getText().trim(),
                txtPropDoc.getText().trim(),
                txtPropDir.getText().trim()
        );
        showInfo("Propietario registrado.");
        clearPropietario();
    }

    private void clearPropietario() {
        txtPropNombre.clear(); txtPropApellido.clear(); txtPropTel.clear();
        txtPropCorreo.clear(); txtPropDoc.clear(); txtPropDir.clear();
    }

    // --------- Acciones: Veterinario ----------
    @FXML
    private void onGuardarVeterinario() {
        if (cbVetEsp.getValue() == null) { showWarn("Selecciona especialidad."); return; }
        app.registrarVeterinario(
                txtVetNombre.getText().trim(),
                txtVetApellido.getText().trim(),
                txtVetTel.getText().trim(),
                txtVetCorreo.getText().trim(),
                txtVetLic.getText().trim(),
                cbVetEsp.getValue()
        );
        showInfo("Veterinario registrado.");
        clearVeterinario();
    }

    private void clearVeterinario() {
        txtVetNombre.clear(); txtVetApellido.clear(); txtVetTel.clear();
        txtVetCorreo.clear(); txtVetLic.clear(); cbVetEsp.setValue(null);
    }

    // --------- Acciones: Mascota ----------
    @FXML
    private void onGuardarMascota() {
        if (cbMascEspecie.getValue() == null) { showWarn("Selecciona especie."); return; }
        int edad;
        try { edad = Integer.parseInt(txtMascEdad.getText().trim()); }
        catch (NumberFormatException e) { showWarn("Edad inválida."); return; }

        app.registrarMascota(
                txtMascNombre.getText().trim(),
                cbMascEspecie.getValue(),
                txtMascRaza.getText().trim(),
                edad,
                txtMascIdVet.getText().trim(),
                txtMascIdProp.getText().trim()
        );
        showInfo("Mascota registrada.");
        clearMascota();
    }

    private void clearMascota() {
        txtMascNombre.clear(); txtMascRaza.clear(); txtMascEdad.clear();
        txtMascIdVet.clear(); txtMascIdProp.clear(); cbMascEspecie.setValue(null);
    }

    // --------- Acciones: Agendar ----------
    @FXML
    private void onAgendarConsulta() {
        if (dpFecha.getValue() == null) { showWarn("Selecciona una fecha."); return; }
        LocalTime hora;
        try { hora = LocalTime.parse(txtHora.getText().trim(), HORA_FMT); }
        catch (Exception e) { showWarn("Hora inválida (usa HH:mm)."); return; }

        Consulta c = app.agendarConsulta(
                dpFecha.getValue(),
                hora,
                txtIdMascotaAgendar.getText().trim(),
                txtLicVetAgendar.getText().trim(),
                txtMotivo.getText().trim()
        );
        showInfo("Consulta agendada: " + c);
        actualizarCitasDelDia(); // refresca lista rápida
        clearAgendar();
    }

    private void clearAgendar() {
        txtIdMascotaAgendar.clear(); txtLicVetAgendar.clear(); txtMotivo.clear();
    }

    // --------- Acciones: Registrar Atención (usa la selección en "Citas del día" rápida) ----------
    @FXML
    private void onRegistrarAtencion() {
        Consulta sel = listCitasDia.getSelectionModel().getSelectedItem();
        if (sel == null) { showWarn("Selecciona una cita de la lista 'Citas hoy' (abajo)."); return; }
        int cant, dosis;
        try {
            cant = Integer.parseInt(txtCant.getText().trim());
            dosis = Integer.parseInt(txtDosis.getText().trim());
        } catch (NumberFormatException ex) { showWarn("Cantidad/Dosis inválidas."); return; }

        app.registrarAtencion(sel, txtDiag.getText().trim(),
                new Tratamiento(txtMed.getText().trim(), cant, dosis));
        showInfo("Atención registrada y enviada a historial.");
        txtDiag.clear(); txtMed.clear(); txtCant.clear(); txtDosis.clear();
        actualizarCitasDelDia();
    }

    // --------- Acciones: Historial ----------
    @FXML
    private void onBuscarHistorial() {
        listHistorial.getItems().setAll(app.historialPorMascota(txtIdMascHist.getText().trim()));
    }

    // --------- Acciones: Citas por día ----------
    @FXML
    private void onBuscarCitasDia() {
        if (dpCitasDia.getValue() == null) { showWarn("Selecciona una fecha."); return; }
        listCitas.getItems().setAll(app.citasPorDia(dpCitasDia.getValue()));
        listCitasDia.getItems().setAll(app.citasPorDia(LocalDate.now())); // refresco “hoy”
    }

    private void actualizarCitasDelDia() {
        listCitasDia.getItems().setAll(app.citasPorDia(LocalDate.now()));
    }

    // --------- Acciones: Buscar Vets ----------
    @FXML
    private void onBuscarVets() {
        if (cbBuscarEsp.getValue() == null) { showWarn("Selecciona especialidad."); return; }
        listVets.getItems().setAll(app.buscarVetsPorEspecialidad(cbBuscarEsp.getValue()));
    }

    // --------- Helpers ----------
    private void showInfo(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK).showAndWait();
    }
    private void showWarn(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
}