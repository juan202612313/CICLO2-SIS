package pe.edu.upeu.syspoo.service;

import java.util.ArrayList;
import org.springframework.stereotype.Service;
import pe.edu.upeu.syspoo.modelo.Usuario;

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
        //return usuarioRepository.findAll();
        return usuarioRepository;
    }
    
    
    public Usuario editarUsuario(Usuario usuario, int index){
        return usuarioRepository.set(index, usuario);
    }
    
    public void eliminarUsuario(int index){        
        usuarioRepository.remove(index);
    }

}