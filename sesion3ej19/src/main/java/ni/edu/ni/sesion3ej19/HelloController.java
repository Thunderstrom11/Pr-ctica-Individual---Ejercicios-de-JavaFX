package ni.edu.ni.sesion3ej19;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej19.util.MyData;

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
    private Button btnRedo;
    @FXML
    private Button btnShow;
    @FXML
    private Label lblCurrent;

    @FXML
    protected void onInsertDataClick() {
        guardarCambio();
    }

    @FXML
    protected void onUndoClick() {
        deshacerCambio();
    }

    @FXML
    protected void onRedoClick() {
        rehacerCambio();
    }

    @FXML
    protected void onShowClick() {
        mostrarEstado();
    }

    private void guardarCambio() {
        try {
            data.guardar(txtInsertData.getText());
            lblMessage.setText("Cambio guardado");
            actualizarEstado();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo guardar el cambio.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void deshacerCambio() {
        try {
            String texto = data.deshacer();
            txtInsertData.setText(texto);
            lblMessage.setText("Se deshizo el último cambio");
            actualizarEstado();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo deshacer.");
        }
    }

    private void rehacerCambio() {
        try {
            String texto = data.rehacer();
            txtInsertData.setText(texto);
            lblMessage.setText("Se rehezo el cambio");
            actualizarEstado();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo rehacer.");
        }
    }

    private void mostrarEstado() {
        actualizarEstado();
        lblMessage.setText(data.hayTexto() ? "Estado actual mostrado" : "Aún no hay texto guardado");
    }

    private void actualizarEstado() {
        String actual = data.getActual();
        lblCurrent.setText("Estado actual: " + (actual.isEmpty() ? "(vacío)" : actual));
    }
}
