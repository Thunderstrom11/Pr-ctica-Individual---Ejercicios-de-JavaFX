package ni.edu.ni.sesion3ej5;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej5.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtInsertData;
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
        agregarEstudiante();
    }

    @FXML
    protected void onSearchClick() {
        buscarEstudiante();
    }

    @FXML
    protected void onDeleteClick() {
        eliminarEstudiante();
    }

    private void agregarEstudiante() {
        try {
            String nombre = obtenerNombre();
            data.add(nombre);
            txtInsertData.clear();
            lblMessage.setText("Estudiante agregado: " + nombre);
            actualizarLista();
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo agregar el estudiante.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private void buscarEstudiante() {
        try {
            String nombre = obtenerNombre();
            int posicion = data.buscar(nombre);
            if (posicion == -1) {
                lblMessage.setText("No se encontró a " + nombre);
            } else {
                lblMessage.setText(nombre + " está en la posición " + posicion);
            }
            actualizarLista();
        } catch (IllegalArgumentException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo buscar el estudiante.");
        }
    }

    private void eliminarEstudiante() {
        try {
            String nombre = obtenerNombre();
            data.eliminar(nombre);
            txtInsertData.clear();
            lblMessage.setText("Estudiante eliminado: " + nombre);
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo eliminar el estudiante.");
        } finally {
            txtInsertData.requestFocus();
        }
    }

    private String obtenerNombre() {
        return txtInsertData.getText();
    }

    private void actualizarLista() {
        lblCount.setText("Cantidad: " + data.getCantidad());
        lblResult.setText("Lista: " + data.listarEstudiantes());
    }
}
