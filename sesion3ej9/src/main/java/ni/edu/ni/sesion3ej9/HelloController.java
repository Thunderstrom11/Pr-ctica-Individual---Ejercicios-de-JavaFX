package ni.edu.ni.sesion3ej9;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej9.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnPush;
    @FXML
    private Button btnPop;
    @FXML
    private Button btnPeek;
    @FXML
    private Button btnShow;
    @FXML
    private Button btnEmpty;
    @FXML
    private Label lblResult;
    @FXML
    private Label lblStack;

    @FXML
    protected void onPushClick() {
        apilar();
    }

    @FXML
    protected void onPopClick() {
        desapilar();
    }

    @FXML
    protected void onPeekClick() {
        verTope();
    }

    @FXML
    protected void onShowClick() {
        mostrarPila();
    }

    @FXML
    protected void onEmptyClick() {
        verificarVacia();
    }

    private void apilar() {
        try {
            int numero = Integer.parseInt(txtInsertData.getText().trim());
            data.push(numero);
            txtInsertData.clear();
            lblMessage.setText("Push: " + numero);
            lblResult.setText("Tope: " + data.peek());
            actualizarPila();
        } catch (NumberFormatException e) {
            lblMessage.setText("Ingresa un número entero");
        } catch (Exception e) {
            lblMessage.setText("No se pudo hacer push.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void desapilar() {
        try {
            int numero = data.pop();
            lblMessage.setText("Pop: " + numero);
            lblResult.setText(data.estaVacia() ? "Tope: (vacío)" : "Tope: " + data.peek());
            actualizarPila();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo hacer pop.");
        }
    }

    private void verTope() {
        try {
            int tope = data.peek();
            lblMessage.setText("Peek: " + tope);
            lblResult.setText("Tope: " + tope);
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo hacer peek.");
        }
    }

    private void mostrarPila() {
        actualizarPila();
        lblMessage.setText("La Pila contiene " + data.getCantidad() + " Elementos");
    }

    private void verificarVacia() {
        boolean vacia = data.estaVacia();
        lblMessage.setText(vacia ? "La pila está vacía" : "La pila no está vacía");
    }

    private void actualizarPila() {
        lblStack.setText("Pila:\n" + data.mostrarPila());
    }
}
