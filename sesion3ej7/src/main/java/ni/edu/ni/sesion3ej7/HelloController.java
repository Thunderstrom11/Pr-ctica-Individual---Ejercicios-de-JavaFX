package ni.edu.ni.sesion3ej7;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej7.util.MyData;
import ni.edu.ni.sesion3ej7.util.Producto;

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
    private Button btnSearch;
    @FXML
    private Button btnUpdate;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnCalculate;
    @FXML
    private Label lblCount;
    @FXML
    private Label lblTotal;
    @FXML
    private Label lblResult;

    @FXML
    protected void onInsertDataClick() {
        agregarProducto();
    }

    @FXML
    protected void onSearchClick() {
        buscarProducto();
    }

    @FXML
    protected void onUpdateClick() {
        modificarCantidad();
    }

    @FXML
    protected void onDeleteClick() {
        eliminarProducto();
    }

    @FXML
    protected void onCalculateClick() {
        calcularTotal();
    }

    private void agregarProducto() {
        try {
            data.add(txtName.getText(), leerCantidad(), leerPrecio());
            limpiarCampos();
            lblMessage.setText("Producto agregado");
            actualizarLista();
        } catch (NumberFormatException e) {
            lblMessage.setText("Cantidad y precio deben ser numéricos");
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo agregar el producto.");
        } finally {
            txtName.requestFocus();
        }
    }

    private void buscarProducto() {
        try {
            Producto producto = data.obtenerProducto(txtName.getText());
            txtQuantity.setText(String.valueOf(producto.getCantidad()));
            txtPrice.setText(Producto.formatear(producto.getPrecio()));
            lblMessage.setText("Encontrado: " + producto);
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo buscar el producto.");
        }
    }

    private void modificarCantidad() {
        try {
            data.modificarCantidad(txtName.getText(), leerCantidad());
            lblMessage.setText("Cantidad actualizada");
            actualizarLista();
        } catch (NumberFormatException e) {
            lblMessage.setText("Ingresa una cantidad numérica válida");
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo modificar la cantidad.");
        }
    }

    private void eliminarProducto() {
        try {
            data.eliminar(txtName.getText());
            limpiarCampos();
            lblMessage.setText("Producto eliminado");
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo eliminar el producto.");
        } finally {
            txtName.requestFocus();
        }
    }

    private void calcularTotal() {
        try {
            double total = data.calcularValorTotal();
            lblTotal.setText("Valor total: C$ " + Producto.formatear(total));
            lblMessage.setText(data.getCantidad() == 0 ? "El inventario está vacío" : "Valor total calculado");
            actualizarLista();
        } catch (Exception e) {
            lblMessage.setText("No se pudo calcular el valor total.");
        }
    }

    private int leerCantidad() {
        return Integer.parseInt(txtQuantity.getText().trim());
    }

    private double leerPrecio() {
        return Double.parseDouble(txtPrice.getText().trim());
    }

    private void limpiarCampos() {
        txtName.clear();
        txtQuantity.clear();
        txtPrice.clear();
    }

    private void actualizarLista() {
        lblCount.setText("Productos: " + data.getCantidad());
        lblResult.setText("Inventario:\n" + data.listarProductos());
    }
}
