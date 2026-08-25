package ni.edu.ni.sesion3ej3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej3.util.MyData;

public class HelloController {

    private MyData data;

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnOrdenar;
    @FXML
    private Label lblOriginales;
    @FXML
    private Label lblOrdenados;

    @FXML
    protected void onInsertDataClick() {
        ingresarDato();
    }

    @FXML
    protected void onOrdenarClick() {
        ordenarNumeros();
    }

    private void ingresarDato() {
        try {
            int numero = Integer.parseInt(txtInsertData.getText().trim());

            if (data == null) {
                data = new MyData(numero);
                lblMessage.setText("Arreglo de " + numero + " elementos. Ingresa el primer número:");
                btnInsertData.setText("Agregar");
                txtInsertData.clear();
                return;
            }

            data.add(numero);
            txtInsertData.clear();

            if (data.getCantidad() < data.getCapacidadMaxima()) {
                lblMessage.setText("Agregado (" + data.getCantidad() + "/" + data.getCapacidadMaxima() + ")");
            } else {
                lblMessage.setText("Arreglo lleno. Pulsa Ordenar.");
                txtInsertData.setDisable(true);
                btnInsertData.setDisable(true);
                btnOrdenar.setDisable(false);
                mostrarOriginales();
                btnOrdenar.requestFocus();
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

    private void ordenarNumeros() {
        try {
            if (data == null || data.getCantidad() == 0) {
                lblMessage.setText("Llena el arreglo antes de ordenar");
                return;
            }

            mostrarOriginales();
            int[] ordenados = data.ordenarAscendente();
            lblOrdenados.setText("Ordenados: " + data.formatear(ordenados));
            lblMessage.setText("Números ordenados de menor a mayor");
        } catch (Exception e) {
            lblMessage.setText("No se pudo ordenar: " + e.getMessage());
        }
    }

    private void mostrarOriginales() {
        lblOriginales.setText("Originales: " + data.formatear(data.obtenerOriginales()));
    }
}
