package ni.edu.ni.sesion3ej12;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej12.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnReverse;
    @FXML
    private Label lblResult;

    @FXML
    protected void onReverseClick() {
        invertirTexto();
    }

    private void invertirTexto() {
        try {
            String original = txtInsertData.getText();
            String invertido = data.invertir(original);
            lblResult.setText("Invertido: " + invertido);
            lblMessage.setText("Texto invertido con pila");
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
            lblResult.setText("Invertido:");
        } catch (Exception e) {
            lblMessage.setText("No se pudo invertir el texto.");
        } finally {
            txtInsertData.requestFocus();
        }
    }
}
