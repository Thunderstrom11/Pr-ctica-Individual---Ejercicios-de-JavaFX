package ni.edu.ni.sesion3ej17;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3ej17.util.Libro;
import ni.edu.ni.sesion3ej17.util.MyData;

public class HelloController {

    private final MyData data = new MyData();

    @FXML
    private Label lblMessage;
    @FXML
    private TextField txtTitle;
    @FXML
    private TextField txtAuthor;
    @FXML
    private Button btnInsertData;
    @FXML
    private Button btnSearch;
    @FXML
    private Button btnLend;
    @FXML
    private Button btnReturn;
    @FXML
    private Label lblCount;
    @FXML
    private Label lblResult;

    @FXML
    protected void onInsertDataClick() {
        registrarLibro();
    }

    @FXML
    protected void onSearchClick() {
        buscarLibro();
    }

    @FXML
    protected void onLendClick() {
        prestarLibro();
    }

    @FXML
    protected void onReturnClick() {
        devolverLibro();
    }

    private void registrarLibro() {
        try {
            data.add(txtTitle.getText(), txtAuthor.getText());
            txtTitle.clear();
            txtAuthor.clear();
            lblMessage.setText("Libro registrado");
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo registrar el libro.");
        } finally {
            txtTitle.requestFocus();
        }
    }

    private void buscarLibro() {
        try {
            Libro libro = data.buscar(txtTitle.getText());
            txtAuthor.setText(libro.getAutor());
            lblMessage.setText("Encontrado: " + libro);
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo buscar el libro.");
        }
    }

    private void prestarLibro() {
        try {
            data.prestar(txtTitle.getText());
            lblMessage.setText("Libro prestado");
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo prestar el libro.");
        }
    }

    private void devolverLibro() {
        try {
            data.devolver(txtTitle.getText());
            lblMessage.setText("Libro devuelto");
            actualizarLista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMessage.setText(e.getMessage());
        } catch (Exception e) {
            lblMessage.setText("No se pudo devolver el libro.");
        }
    }

    private void actualizarLista() {
        lblCount.setText("Disponibles: " + data.contarDisponibles() + " de " + data.getCantidad());
        lblResult.setText("Libros:\n" + data.listarLibros());
    }
}
