package ni.edu.ni.sesion3ej6;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej6.util.Contacto;
import ni.edu.ni.sesion3ej6.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtPhone;
    @FXML
    private TextField txtEmail;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnSearch;
    @FXML
    private Button btnDelete;
    @FXML
    private Label lblCount;
    @FXML
    private Label lblResult;

    @FXML
    protected void onInsertDataClick() {
        agregarContacto();
    }

    @FXML
    protected void onSearchClick() {
        buscarContacto();
    }

    @FXML
    protected void onDeleteClick() {
        eliminarContacto();
    }

    private void agregarContacto() {
        try {
            data.add(txtName.getText(), txtPhone.getText(), txtEmail.getText());
            limpiarCampos();
            lblMessage.setText("Contacto agregado");
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo agregar el contacto.");
        } finally {
            txtName.requestFocus();
        }
    }

    private void buscarContacto() {
        try {
            Contacto contacto = data.obtenerContacto(txtName.getText());
            txtPhone.setText(contacto.getTelefono());
            txtEmail.setText(contacto.getCorreo());
            lblMessage.setText("Encontrado: " + contacto);
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo buscar el contacto.");
        }
    }

    private void eliminarContacto() {
        try {
            data.eliminar(txtName.getText());
            limpiarCampos();
            lblMessage.setText("Contacto eliminado");
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo eliminar el contacto.");
        } finally {
            txtName.requestFocus();
        }
    }

    private void limpiarCampos() {
        txtName.clear();
        txtPhone.clear();
        txtEmail.clear();
    }

    private void actualizarLista() {
        lblCount.setText("Cantidad: " + data.getCantidad());
        lblResult.setText("Agenda:\n" + data.listarContactos());
    }
}
