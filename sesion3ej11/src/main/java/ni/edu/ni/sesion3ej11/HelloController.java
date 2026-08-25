package ni.edu.ni.sesion3ej11;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej11.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnCheck;
    @FXML
    private Label lblResult;

    @FXML
    protected void onCheckClick() {
        verificarExpresion();
    }

    private void verificarExpresion() {
        try {
            String expresion = txtInsertData.getText();
            boolean balanceada = data.estanBalanceados(expresion);
            lblResult.setText(data.explicar(expresion));
            lblMessage.setText(balanceada ? "Expresión válida" : "Expresión inválida");
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
            lblResult.setText("Resultado:");
        } catch (Exception e) {
            lblMessage.setText("No se pudo verificar la expresión.");
        } finally {
            txtInsertData.requestFocus();
        }
    }
}
