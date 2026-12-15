package ec.edu.epn.primerainterfazjfx.controlador;

import ec.edu.epn.primerainterfazjfx.dao.UsuarioDAO;
import ec.edu.epn.primerainterfazjfx.excepciones.CredencialesInvalidasException;
import ec.edu.epn.primerainterfazjfx.modelo.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.sql.SQLException;

public class LoginController {

    @FXML
    private Label IbMensaje;

    @FXML
    private Button btnIngresar;

    @FXML
    private TextField txtClave;

    @FXML
    private TextField txtUsuario;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    void onIngresarClick(ActionEvent event) {
        try {
            Usuario u = usuarioDAO.login(txtUsuario.getText(), txtClave.getText());
            IbMensaje.setText("Bienvenido, "+u.getNombre());
        } catch (CredencialesInvalidasException e) {
            IbMensaje.setText(e.getMessage());
        } catch (SQLException e) {
            IbMensaje.setText("Error de conexion: " + e.getMessage());
        }
    }
}

