package ni.edu.ni.sesion3ej15;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej15.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnPrint;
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
        agregarDocumento();
    }

    @FXML
    protected void onPrintClick() {
        imprimirDocumento();
    }

    @FXML
    protected void onNextClick() {
        mostrarSiguiente();
    }

    private void agregarDocumento() {
        try {
            data.agregar(txtInsertData.getText());
            txtInsertData.clear();
            lblMessage.setText("Documento agregado a la cola");
            actualizarVista();
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo agregar el documento.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void imprimirDocumento() {
        try {
            String documento = data.imprimir();
            lblMessage.setText("Imprimiendo: " + documento);
            actualizarVista();
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo imprimir el documento.");
        }
    }

    private void mostrarSiguiente() {
        try {
            lblNext.setText("Siguiente: " + data.mostrarSiguiente());
            lblMessage.setText("Siguiente documento en cola");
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
        lblCount.setText("Documentos pendientes: " + data.getCantidad());
        lblResult.setText("Cola:\n" + data.listarDocumentos());
    }
}
