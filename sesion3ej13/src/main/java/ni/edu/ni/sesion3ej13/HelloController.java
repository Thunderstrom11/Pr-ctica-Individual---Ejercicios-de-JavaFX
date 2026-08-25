package ni.edu.ni.sesion3ej13;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej13.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnAttend;
    @FXML
    private Button btnNext;
    @FXML
    private Label lblCount;
    @FXML
    private Label lblNext;
    @FXML
    private Label lblResult;

    @FXML
    protected void onInsertDataClick() {
        agregarCliente();
    }

    @FXML
    protected void onAttendClick() {
        atenderCliente();
    }

    @FXML
    protected void onNextClick() {
        mostrarSiguiente();
    }

    private void agregarCliente() {
        try {
            data.agregar(txtInsertData.getText());
            txtInsertData.clear();
            lblMessage.setText("Cliente agregado a la cola");
            actualizarVista();
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo agregar el cliente.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void atenderCliente() {
        try {
            String cliente = data.atender();
            lblMessage.setText("Se atendió a: " + cliente);
            actualizarVista();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo atender al cliente.");
        }
    }

    private void mostrarSiguiente() {
        try {
            lblNext.setText("Siguiente Cliente: " + data.mostrarSiguiente());
            lblMessage.setText("Siguiente cliente en espera");
            actualizarCantidadYLista();
        } catch (IllegalStateException e) {
            lblNext.setText("Siguiente Cliente: ninguno");
            lblMessage.setText(e.getMessage());
        }
    }

    private void actualizarVista() {
        if (data.estaVacia()) {
            lblNext.setText("Siguiente Cliente: ninguno");
        } else {
            lblNext.setText("Siguiente Cliente: " + data.mostrarSiguiente());
        }
        actualizarCantidadYLista();
    }

    private void actualizarCantidadYLista() {
        lblCount.setText("Faltan: " + data.getCantidad() + " Clientes");
        lblResult.setText("Cola:\n" + data.listarClientes());
    }
}
