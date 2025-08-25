package pe.edu.upeu.syspook.controller

import javafx.collections.FXCollections
import javafx.collections.ObservableList
import javafx.fxml.FXML
import javafx.scene.control.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component
import pe.edu.upeu.syspook.modelo.Usuario
import pe.edu.upeu.syspook.servicio.UsuarioService
import pe.edu.upeu.syspook.utils.makeNumeric

@Component
class IndexController{

    @Autowired
    private lateinit var usuarioService: UsuarioService

    @FXML
    private lateinit var txtNombre: TextField

    @FXML
    private lateinit var txtDni: TextField

    @FXML
    private lateinit var txtNum1: TextField

    @FXML
    private lateinit var txtNum2: TextField

    @FXML
    private lateinit var txtResultado: TextField


    @FXML
    private lateinit var listView1: ListView<Usuario>

    private lateinit var listaDeUsuarios: ObservableList<Usuario>

    @FXML
    private lateinit var cbxOper: ComboBox<String>

    private var index = -1
    private lateinit var u: Usuario

    private lateinit var opcionesOper: ObservableList<String>

    @FXML
    fun initialize() {
        // 1. Inicializar la ObservableList
        listaDeUsuarios = FXCollections.observableArrayList()
        // 2. Asignar la lista al ListView
        listView1.items = listaDeUsuarios

        txtNum1.makeNumeric()
        txtNum2.makeNumeric()

        opcionesOper = FXCollections.observableArrayList("+", "-", "/", "*")
        cbxOper.items = opcionesOper
        cbxOper.selectionModel.selectFirst()
    }


    fun listar() {
        listaDeUsuarios.clear()
        for (usuario in usuarioService.listarUsuario()) {
            listaDeUsuarios.add(usuario)
        }
    }


    @FXML
    private fun registrar() {
        if (index == -1) {
            var usuario = Usuario(nombre = txtNombre.text, dni = txtDni.text)
            usuarioService.saveUsuario(usuario)
        } else {
            u.nombre = txtNombre.text
            u.dni = txtDni.text
            usuarioService.editarUsuario(u, index)
            index = -1
        }
        listar()
        limpiarForm()
    }

    @FXML
    private fun eliminar() {
        index = listView1.selectionModel.selectedIndex
        if (index != -1) {
            usuarioService.eliminarUsuario(index)
            index = -1
        }
        listar()
    }

    @FXML
    private fun editar() {
        index = listView1.selectionModel.selectedIndex
        if (index != -1) {
            u = listView1.selectionModel.selectedItem
            txtNombre.text = u.nombre
            txtDni.text = u.dni
        }
    }

    private fun limpiarForm() {
        txtNombre.text = ""
        txtDni.text = ""
    }

    @FXML
    private fun operar() {
        val oper = cbxOper.selectionModel.selectedItem.first()
        val dato = when (oper) {
            '+' -> txtNum1.text.toDouble() + txtNum2.text.toDouble()
            '-' -> txtNum1.text.toDouble() - txtNum2.text.toDouble()
            '/' -> txtNum1.text.toDouble() / txtNum2.text.toDouble()
            '*' -> txtNum1.text.toDouble() * txtNum2.text.toDouble()
            else -> throw AssertionError()
        }
        txtResultado.text = dato.toString()
    }
}