package ni.edu.ni.sesion3ej2;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej2.util.MyData;

public class HelloController {

    private MyData data;
    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnInsertData;
    @FXML
    private Label lblItem;
    @FXML
    private TextField txtItem;
    @FXML
    private Button btnAnalize;
    @FXML
    private Label lblExistence;
    @FXML
    private Label lblPotition;
    @FXML
    private Label lblCuantity;

    @FXML
    protected void onInsertDataClick() {
        Start();


    }

    private void Start(){

        try {
            int numero = Integer.parseInt(txtInsertData.getText().trim());


            if (data == null) {
                data = new MyData(numero);
                lblMessage.setText("Arreglo de " + numero + " elementos. Ingresa el primer elemento:");
                btnInsertData.setText("Agregar");
                txtInsertData.clear();
                return;
            }


            data.add(numero);
            txtInsertData.clear();

            if (data.getCantidad() < data.getCapacidadMaxima()) {
                lblMessage.setText("Agregado (" + data.getCantidad() + "/" + data.getCapacidadMaxima() + ") ");
            } else {
                lblMessage.setText("Arreglo lleno");
                txtInsertData.setDisable(true);
                btnInsertData.setDisable(true);
                txtItem.requestFocus();
            }

        } catch (NumberFormatException e) {
            lblMessage.setText("Ingresa un número entero");
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } finally {
            if (!txtInsertData.isDisabled()) {
                txtInsertData.requestFocus();
            }
        }
    }

    @FXML
    protected void onAnalizeClick() {
        try {
            if (data == null || data.getCantidad() == 0) {
                lblMessage.setText("Llena el arreglo antes de analizar");
                return;
            }

            int item = Integer.parseInt(txtItem.getText().trim());

            boolean existe = data.getExistence(item);
            lblExistence.setText("Existe: " + (existe ? "Sí" : "No"));

            int pos = data.getPosicion(item);
            lblPotition.setText("En qué posición: " + (pos != -1 ? pos : "No encontrado"));

            int veces = data.getOcurrencia(item);
            lblCuantity.setText("Cuántas veces: " + veces);

        } catch (NumberFormatException e) {
            lblMessage.setText("Ingresa un número válido para analizar.");
        }



    }
}
