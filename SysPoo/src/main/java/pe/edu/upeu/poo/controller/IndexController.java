package pe.edu.upeu.poo.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pe.edu.upeu.poo.modelo.Usuario;
import pe.edu.upeu.poo.service.UsuarioService;
import pe.edu.upeu.poo.utils.TextFieldUtils;

@Component
public class IndexController {
    @Autowired
    private UsuarioService usuarioService;

    @FXML
    private TextField txtNombre, txtDni, txtNum1, txtNum2, txtResultado;

    @FXML
    private Button btnGuardar, btnEliminar, btnEditar, btnOperador;

    @FXML
    private ListView<Usuario> listView1;

    private ObservableList<Usuario> listaDeUsuarios;

    @FXML
    private ComboBox cbxOper;

    int index=-1;
    Usuario u;

    private ObservableList<String> opcionesOper;

    @FXML
    public void initialize() {
        // 1. Inicializar la ObservableList
        listaDeUsuarios = FXCollections.observableArrayList();
        // 2. Asignar la lista al ListView
        listView1.setItems(listaDeUsuarios);

        TextFieldUtils.makeNumeric(txtNum1);
        TextFieldUtils.makeNumeric(txtNum2);

        opcionesOper= FXCollections.observableArrayList("+", "-",  "/", "*");
        cbxOper.setItems(opcionesOper);
        cbxOper.getSelectionModel().selectFirst();
    }


    public void listar(){
        listaDeUsuarios.clear();
        for (Usuario u: usuarioService.listarUsuario()){
            listaDeUsuarios.add(u);
        }

    }


    @FXML
    private void registrar() {
        if(index==-1){
            u=new Usuario();
            u.setNombre(txtNombre.getText());
            u.setDni(txtDni.getText());
            usuarioService.saveUsuario(u);
        }else{
            u.setNombre(txtNombre.getText());
            u.setDni(txtDni.getText());
            usuarioService.editarUsuario(u, index);
            index=-1;
        }
        listar();
        limpiarForm();
    }

    @FXML
    private void eliminar(){
        index=listView1.getSelectionModel().getSelectedIndex();
        if (index!=-1){
            usuarioService.eliminarUsuario(index);
            index=-1;
        }
        listar();
    }

    @FXML
    private  void editar(){
        index=listView1.getSelectionModel().getSelectedIndex();
        if (index!=-1){
            u=listView1.getSelectionModel().getSelectedItem();
            txtNombre.setText(u.getNombre());
            txtDni.setText(u.getDni());
        }
    }

    private void limpiarForm(){
        txtNombre.setText("");
        txtDni.setText("");
    }

    @FXML
    private void operar(){
        char oper=cbxOper.getSelectionModel().getSelectedItem().toString().charAt(0);
        double dato=0.0;
        switch (oper) {
            case '+':{dato=(Double.parseDouble(txtNum1.getText().toString())+Double.parseDouble(txtNum2.getText().toString())); } break;
            case '-':{dato=(Double.parseDouble(txtNum1.getText().toString())-Double.parseDouble(txtNum2.getText().toString())); } break;
            case '/':{dato=(Double.parseDouble(txtNum1.getText().toString())/Double.parseDouble(txtNum2.getText().toString())); } break;
            case '*':{dato=(Double.parseDouble(txtNum1.getText().toString())*Double.parseDouble(txtNum2.getText().toString())); } break;
            default: throw new AssertionError();
        }
        txtResultado.setText(String.valueOf(dato));
    }


}


