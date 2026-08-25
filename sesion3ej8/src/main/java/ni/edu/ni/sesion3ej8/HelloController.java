package ni.edu.ni.sesion3ej8;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej8.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnCalculate;
    @FXML
    private Label lblResult;
    @FXML
    private Label lblCount;
    @FXML
    private Label lblHistory;

    @FXML
    protected void onCalculateClick() {
        calcularOperacion();
    }

    private void calcularOperacion() {
        try {
            String registro = data.calcular(txtInsertData.getText());
            lblResult.setText("Resultado: " + registro);
            lblMessage.setText("Operación agregada al historial");
            actualizarHistorial();
            txtInsertData.clear();
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo calcular la operación.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void actualizarHistorial() {
        lblCount.setText("Operaciones: " + data.getCantidad());
        lblHistory.setText("Historial:\n" + data.listarHistorial());
    }
}
