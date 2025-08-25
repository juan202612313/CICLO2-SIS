package pe.edu.upeu.asistencia.control;


import javafx.fxml.FXML;
import org.springframework.stereotype.Controller;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.awt.*;

@Controller
public class AsistenciaControlle {

    @FXML
    private TextField txtnum1;

    @FXML
    private TextField txtnum2;

    @FXML
    private Label result;

    @FXML
    private Button btnsumar;

    @FXML
    private void sumar() {
        try {
            int n1 = Integer.parseInt(txtnum1.getText());
            int n2 = Integer.parseInt(txtnum2.getText());
            int suma = n1 + n2;
            result.setText("Resultado: " + suma);
        } catch (NumberFormatException e) {
            result.setText("Error: ingrese números válidos");
        }
    }
}
