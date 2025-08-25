package pe.edu.upeu.poo.service;

import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.poo.modelo.Usuario;
//import pe.edu.upeu.poo.repository.UsuarioRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {
    /*private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }*/

    List<Usuario> usuarioRepository=new ArrayList<>();

    //@Transactional
    public Usuario saveUsuario(Usuario usuario) {
        //return usuarioRepository.save(usuario);
        usuarioRepository.add(usuario);
        return usuario;
    }

    public List<Usuario> listarUsuario() {
       // return usuarioRepository.findAll();
        return usuarioRepository;
    }

    public Usuario editarUsuario(Usuario usuario, int index){
        return usuarioRepository.set(index, usuario);
    }

    public void eliminarUsuario(int index){
        usuarioRepository.remove(index);
    }

}