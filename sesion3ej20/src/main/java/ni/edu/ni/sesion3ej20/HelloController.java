package ni.edu.ni.sesion3ej20;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import ni.edu.ni.sesion3ej20.util.Actividad;
import ni.edu.ni.sesion3ej20.util.MyData;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtTitle;
    @FXML
    private DatePicker dpDate;
    @FXML
    private ComboBox<String> cmbHour;
    @FXML
    private ComboBox<String> cmbMinute;
    @FXML
    private Button btnInsertData;
    @FXML
    private DatePicker dpSummary;
    @FXML
    private Button btnSummary;
    @FXML
    private Button btnUndo;
    @FXML
    private Label lblNext;
    @FXML
    private Label lblCount;
    @FXML
    private VBox boxPending;
    @FXML
    private Label lblHistory;

    @FXML
    public void initialize() {
        cmbHour.getItems().addAll(MyData.HORAS);
        cmbMinute.getItems().addAll(MyData.MINUTOS);
        cmbHour.setValue("08");
        cmbMinute.setValue("00");
        dpDate.setValue(LocalDate.now());
        dpSummary.setValue(LocalDate.now());
    }

    @FXML
    protected void onInsertDataClick() {
        agregarActividad();
    }

    @FXML
    protected void onSummaryClick() {
        mostrarResumen();
    }

    @FXML
    protected void onUndoClick() {
        deshacerCompletado();
    }

    private void agregarActividad() {
        try {
            data.agregar(txtTitle.getText(), dpDate.getValue(), leerHora());
            txtTitle.clear();
            lblMessage.setText("Actividad agregada");
            if (mismaFecha(dpDate.getValue(), dpSummary.getValue())) {
                mostrarResumen();
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo agregar la actividad.");
        } finally {
            txtTitle.requestFocus();
        }
    }

    private void mostrarResumen() {
        try {
            LocalDate dia = dpSummary.getValue();
            data.prepararColaDelDia(dia);
            Actividad[] delDia = data.obtenerPendientesDelDia(dia);
            pintarPendientes(delDia);
            Actividad siguiente = data.siguienteDelDia();
            lblNext.setText(siguiente == null
                    ? "Siguiente: ninguna"
                    : "Siguiente: " + siguiente.textoPendiente());
            lblCount.setText("Pendientes del día: " + delDia.length);
            lblHistory.setText("Historial:\n" + data.listarHistorial());
            lblMessage.setText("Resumen del " + dia.format(Actividad.FORMATO_FECHA));
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo generar el resumen.");
        }
    }

    private void completarActividad(Actividad actividad) {
        try {
            data.completar(actividad, LocalDateTime.now());
            lblMessage.setText("Completada: " + actividad.getTitulo());
            mostrarResumen();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo completar la actividad.");
        }
    }

    private void deshacerCompletado() {
        try {
            data.deshacerUltima();
            lblMessage.setText("Se deshizo la última actividad completada");
            mostrarResumen();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo deshacer.");
        }
    }

    private void pintarPendientes(Actividad[] delDia) {
        boxPending.getChildren().clear();
        if (delDia.length == 0) {
            boxPending.getChildren().add(new Label("(sin actividades pendientes)"));
            return;
        }
        for (Actividad actividad : delDia) {
            Label lblItem = new Label(actividad.textoPendiente());
            lblItem.setPrefWidth(320);
            CheckBox chkDone = new CheckBox("Completada");
            chkDone.setOnAction(event -> {
                if (chkDone.isSelected()) {
                    completarActividad(actividad);
                }
            });
            HBox fila = new HBox(12, lblItem, chkDone);
            boxPending.getChildren().add(fila);
        }
    }

    private LocalTime leerHora() {
        if (cmbHour.getValue() == null || cmbMinute.getValue() == null) {
            throw new IllegalArgumentException("Selecciona la hora.");
        }
        return LocalTime.of(Integer.parseInt(cmbHour.getValue()), Integer.parseInt(cmbMinute.getValue()));
    }

    private boolean mismaFecha(LocalDate una, LocalDate otra) {
        return una != null && una.equals(otra);
    }
}
