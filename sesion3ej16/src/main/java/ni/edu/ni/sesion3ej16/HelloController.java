package ni.edu.ni.sesion3ej16;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej16.util.MyData;
import ni.edu.ni.sesion3ej16.util.Producto;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtQuantity;
    @FXML
    private TextField txtPrice;
    @FXML
    private Button btnInsertData;
    @FXML
    private TextField txtDiscount;
    @FXML
    private Button btnDiscount;
    @FXML
    private Button btnCalculate;
    @FXML
    private Label lblResult;
    @FXML
    private Label lblSubtotal;
    @FXML
    private Label lblDiscount;
    @FXML
    private Label lblIva;
    @FXML
    private Label lblTotal;

    @FXML
    protected void onInsertDataClick() {
        registrarProducto();
    }

    @FXML
    protected void onDiscountClick() {
        aplicarDescuento();
    }

    @FXML
    protected void onCalculateClick() {
        calcularTotales();
    }

    private void registrarProducto() {
        try {
            data.add(txtName.getText(), leerEntero(txtQuantity, "la cantidad"), leerDecimal(txtPrice, "el precio"));
            txtName.clear();
            txtQuantity.clear();
            txtPrice.clear();
            lblMessage.setText("Producto registrado");
            lblResult.setText("Productos:\n" + data.listarProductos());
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo registrar el producto.");
        } finally {
            txtName.requestFocus();
        }
    }

    private void aplicarDescuento() {
        try {
            data.aplicarDescuento(leerDecimal(txtDiscount, "el descuento"));
            lblMessage.setText("Descuento aplicado: " + Producto.formatear(data.getPorcentajeDescuento()) + "%");
            actualizarMontos();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo aplicar el descuento.");
        }
    }

    private void calcularTotales() {
        try {
            actualizarMontos();
            lblMessage.setText("Totales calculados");
        } catch (IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudieron calcular los totales.");
        }
    }

    private void actualizarMontos() {
        lblResult.setText("Productos:\n" + data.listarProductos());
        lblSubtotal.setText("Subtotal: C$ " + Producto.formatear(data.calcularSubtotal()));
        lblDiscount.setText("Descuento (" + Producto.formatear(data.getPorcentajeDescuento())
                + "%): C$ " + Producto.formatear(data.calcularMontoDescuento()));
        lblIva.setText("IVA (15%): C$ " + Producto.formatear(data.calcularIva()));
        lblTotal.setText("Total: C$ " + Producto.formatear(data.calcularTotal()));
    }

    private int leerEntero(TextField campo, String nombre) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ingresa un número entero en " + nombre + ".");
        }
    }

    private double leerDecimal(TextField campo, String nombre) {
        try {
            return Double.parseDouble(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ingresa un número válido en " + nombre + ".");
        }
    }
}
