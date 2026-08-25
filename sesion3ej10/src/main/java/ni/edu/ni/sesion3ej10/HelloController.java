package ni.edu.ni.sesion3ej10;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej10.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnUndo;
    @FXML
    private Button btnShow;
    @FXML
    private Label lblCurrent;
    @FXML
    private Label lblResult;

    @FXML
    protected void onInsertDataClick() {
        guardarOperacion();
    }

    @FXML
    protected void onUndoClick() {
        deshacerOperacion();
    }

    @FXML
    protected void onShowClick() {
        mostrarActual();
    }

    private void guardarOperacion() {
        try {
            data.guardar(txtInsertData.getText());
            txtInsertData.clear();
            lblMessage.setText("Operación guardada");
            actualizarVista();
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo guardar la operación.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void deshacerOperacion() {
        try {
            String eliminada = data.deshacer();
            lblMessage.setText("Se deshizo: " + eliminada);
            actualizarVista();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo deshacer.");
        }
    }

    private void mostrarActual() {
        try {
            lblCurrent.setText("Operación actual: " + data.obtenerActual());
            lblMessage.setText("Operación actual: " + data.obtenerActual());
        } catch (IllegalStateException e) {
            lblCurrent.setText("Operación actual: ninguna");
            lblMessage.setText(e.getMessage());
        }
    }

    private void actualizarVista() {
        if (data.estaVacia()) {
            lblCurrent.setText("Operación actual: ninguna");
        } else {
            lblCurrent.setText("Operación actual: " + data.obtenerActual());
        }
        lblResult.setText("Historial:\n" + data.listarOperaciones());
    }
}
