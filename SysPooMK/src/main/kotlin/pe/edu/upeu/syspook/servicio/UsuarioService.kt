package pe.edu.upeu.syspook.servicio

import org.springframework.stereotype.Service
import pe.edu.upeu.syspook.modelo.Usuario

@Service
class UsuarioService {

    /*private val usuarioRepository: UsuarioRepository
    constructor(usuarioRepository: UsuarioRepository) {
        this.usuarioRepository = usuarioRepository
    }*/

    var usuarioRepository: MutableList<Usuario> = mutableListOf()

    //@Transactional
    fun saveUsuario(usuario: Usuario): Usuario {
        //return usuarioRepository.save(usuario)
        usuarioRepository.add(usuario)
        return usuario
    }

    fun listarUsuario(): List<Usuario> {
        // return usuarioRepository.findAll()
        return usuarioRepository
    }

    fun editarUsuario(usuario: Usuario, index: Int): Usuario {
        return usuarioRepository.set(index, usuario)
    }

    fun eliminarUsuario(index: Int) {
        usuarioRepository.removeAt(index)
    }
}