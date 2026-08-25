package ni.edu.ni.sesion3;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.ni.sesion3.util.MisDatos;

import java.util.concurrent.Callable;

public class HelloController {

    MisDatos datos = new MisDatos();
    @FXML
    private TextField txtNumber;

    @FXML
    private Label lblNumber;

    @FXML
    private Label lblMax;

    @FXML
    private Label lblMin;

    @FXML
    private Label lblAverage;

    @FXML
    private Label lblSum;

    @FXML
    private Label lblPairs;

    @FXML
    private Label lblOdd;


    @FXML
    protected void onCalClick() {
        add();
    }

    private void add() {
        try {

            int number = Integer.parseInt(txtNumber.getText().trim());

            datos.add(number);


            lblMax.setText("Max: " + datos.getMax());
            lblMin.setText("Min: " + datos.getMin());
            lblAverage.setText("Prom: " + datos.getAverage());
            lblSum.setText("Sum: " + datos.getSum());
            lblPairs.setText("Pairs: " + datos.getPairs());
            lblOdd.setText("Odd: " + datos.getOdd());
            txtNumber.clear();
            lblNumber.setText("");

        } catch (NumberFormatException e) {
            lblNumber.setText("Error: Ingrese un número entero.");
            txtNumber.selectAll();

        } catch (ArrayIndexOutOfBoundsException | IllegalStateException e) {
            lblNumber.setText("Error: El arreglo esta lleno.");

        } catch (Exception e) {
            lblNumber.setText("Error: " + e.getMessage());

        } finally {
            txtNumber.requestFocus();
        }
    }
}

