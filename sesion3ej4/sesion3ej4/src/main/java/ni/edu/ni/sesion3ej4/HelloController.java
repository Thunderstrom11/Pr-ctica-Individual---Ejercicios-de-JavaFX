package ni.edu.ni.sesion3ej4;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej4.util.MyData;

public class HelloController {

    private MyData data;

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnCalculate;
    @FXML
    private Label lblAverage;
    @FXML
    private Label lblHighest;
    @FXML
    private Label lblLowest;
    @FXML
    private Label lblPassed;
    @FXML
    private Label lblFailed;

    @FXML
    protected void onInsertDataClick() {
        ingresarDato();
    }

    @FXML
    protected void onCalculateClick() {
        calcularEstadisticas();
    }

    private void ingresarDato() {
        try {
            if (data == null) {
                int cantidad = Integer.parseInt(txtInsertData.getText().trim());
                data = new MyData(cantidad);
                lblMessage.setText("Grupo de " + cantidad + " estudiantes. Ingresa la primera nota:");
                btnInsertData.setText("Agregar");
                txtInsertData.clear();
                return;
            }

            double nota = Double.parseDouble(txtInsertData.getText().trim());
            data.add(nota);
            txtInsertData.clear();

            if (data.getCantidad() < data.getCapacidadMaxima()) {
                lblMessage.setText("Nota agregada (" + data.getCantidad() + "/" + data.getCapacidadMaxima() + ")");
            } else {
                lblMessage.setText("Notas completas. Pulsa Calcular.");
                txtInsertData.setDisable(true);
                btnInsertData.setDisable(true);
                btnCalculate.setDisable(false);
                btnCalculate.requestFocus();
            }
        } catch (NumberFormatException e) {
            lblMessage.setText(data == null ? "Ingresa un número entero de estudiantes" : "Ingresa una nota numérica");
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } finally {
            if (!txtInsertData.isDisabled()) {
                txtInsertData.requestFocus();
            }
        }
    }

    private void calcularEstadisticas() {
        try {
            if (data == null || data.getCantidad() == 0) {
                lblMessage.setText("Registra las notas antes de calcular");
                return;
            }

            lblAverage.setText("Promedio general: " + data.formatearNota(data.calcularPromedio()));
            lblHighest.setText("Nota mayor: " + data.formatearNota(data.obtenerNotaMayor()));
            lblLowest.setText("Nota menor: " + data.formatearNota(data.obtenerNotaMenor()));
            lblPassed.setText("Aprobados: " + data.contarAprobados());
            lblFailed.setText("Reprobados: " + data.contarReprobados());
            lblMessage.setText("Estadísticas calculadas (aprueba con " + (int) MyData.NOTA_APROBACION + ")");
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        }
    }
}
