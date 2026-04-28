package mx.utez.rescate.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import mx.utez.rescate.model.Prestamo;
import mx.utez.rescate.repository.PrestamoFileRepository;
import mx.utez.rescate.service.PrestamoService;

public class MainController {

    @FXML private TextField txtFolio;
    @FXML private TextField txtAlumno;
    @FXML private TextField txtEquipo;

    @FXML private TableView<Prestamo> table;
    @FXML private TableColumn<Prestamo, String> colFolio;
    @FXML private TableColumn<Prestamo, String> colAlumno;
    @FXML private TableColumn<Prestamo, String> colEquipo;
    @FXML private TableColumn<Prestamo, String> colEstatus;

    private final PrestamoService service = new PrestamoService();
    private final ObservableList<Prestamo> tableItems = FXCollections.observableArrayList();
    private final PrestamoFileRepository repository = new PrestamoFileRepository();

    @FXML
    public void initialize() {
        colFolio.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getFolio()));
        colAlumno.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getAlumno()));
        colEquipo.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getEquipo()));
        colEstatus.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getEstatus().name()));
        service.loadFromFile();
        refreshTable();

        table.setItems(tableItems);
        // ERROR INTENCIONAL (E2): no carga al iniciar.
        // PISTA: si data/prestamos.csv tiene datos pero la tabla inicia vacía, revisa initialize().
        // service.loadFromFile();
        onRecargarArchivo();
        // refreshTable();
    }

    @FXML
    public void onAgregar() {
        String folio = txtFolio.getText();
        String alumno = txtAlumno.getText();
        String equipo = txtEquipo.getText();
        String err = service.add(txtFolio.getText(), txtAlumno.getText(), txtEquipo.getText());
        if (err != null) {
            alert(Alert.AlertType.ERROR, err);
            return;
        }
        clearForm();
        // ERROR INTENCIONAL (E3): no se reflejan cambios en tabla.
        // PISTA: revisa qué lista está ligada al TableView.
        refreshTable();
    }

    @FXML
    public void onCambiarEstatus() {
        Prestamo sel = table.getSelectionModel().getSelectedItem();
        String folio = sel != null ? sel.getFolio() : null;

        String err = service.toggleStatus(folio);
        if (err != null) {
            alert(Alert.AlertType.ERROR, err);
            return;
        }
        refreshTable();
    }

    @FXML
    public void onEliminar() {
        Prestamo sel = table.getSelectionModel().getSelectedItem();
        String folio = sel != null ? sel.getFolio() : null;

        String err = service.delete(folio);
        if (err != null) {
            alert(Alert.AlertType.ERROR, err);
            return;
        }
        refreshTable();
    }

    @FXML
    public void onRecargarArchivo() {
        service.loadFromFile();
        refreshTable();
    }

    private void refreshTable() {
        // ERROR INTENCIONAL (E3): se crea una lista temporal pero NO se aplica a la tabla.
        ObservableList<Prestamo> temp = FXCollections.observableArrayList(service.getAll());
        tableItems.setAll(temp);
        // Falta tableItems.setAll(...) o table.setItems(...)
    }

    private void clearForm() {
        txtFolio.clear();
        txtAlumno.clear();
        txtEquipo.clear();
        txtFolio.requestFocus();
    }

    private void alert(Alert.AlertType type, String msg) {
        Alert a = new Alert(type);
        a.setTitle(type == Alert.AlertType.ERROR ? "Error" : "Info");
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
