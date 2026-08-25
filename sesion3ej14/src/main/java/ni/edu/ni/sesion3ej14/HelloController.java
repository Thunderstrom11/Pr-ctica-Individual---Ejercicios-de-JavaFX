package ni.edu.ni.sesion3ej14;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej14.util.MyData;
import ni.edu.ni.sesion3ej14.util.Turno;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnCall;
    @FXML
    private Button btnNext;
    @FXML
    private Label lblCount;
    @FXML
    private Label lblCurrent;
    @FXML
    private Label lblNext;
    @FXML
    private Label lblResult;

    @FXML
    protected void onInsertDataClick() {
        generarTurno();
    }

    @FXML
    protected void onCallClick() {
        llamarTurno();
    }

    @FXML
    protected void onNextClick() {
        mostrarSiguiente();
    }

    private void generarTurno() {
        try {
            Turno turno = data.generarTurno(txtInsertData.getText());
            txtInsertData.clear();
            lblMessage.setText("Turno generado: " + turno);
            actualizarVista();
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo generar el turno.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void llamarTurno() {
        try {
            Turno turno = data.llamarTurno();
            lblCurrent.setText("Llamando: " + turno);
            lblMessage.setText("Turno llamado: " + turno.getCodigo());
            actualizarVista();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo llamar el turno.");
        }
    }

    private void mostrarSiguiente() {
        try {
            lblNext.setText("Siguiente: " + data.mostrarSiguiente());
            lblMessage.setText("Siguiente turno en espera");
            actualizarPendientes();
        } catch (IllegalStateException e) {
            lblNext.setText("Siguiente: ninguno");
            lblMessage.setText(e.getMessage());
        }
    }

    private void actualizarVista() {
        if (data.estaVacia()) {
            lblNext.setText("Siguiente: ninguno");
        } else {
            lblNext.setText("Siguiente: " + data.mostrarSiguiente());
        }
        actualizarPendientes();
    }

    private void actualizarPendientes() {
        lblCount.setText("Clientes pendientes: " + data.getCantidad());
        lblResult.setText("Cola:\n" + data.listarPendientes());
    }
}
