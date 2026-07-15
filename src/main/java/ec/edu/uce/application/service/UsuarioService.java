package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Usuario;
import ec.edu.uce.infrastructure.repository.UsuarioRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class UsuarioService {

    @Inject
    private UsuarioRepositoryImpl usuarioRepositoryImpl;

    public void guardaUsuario(Usuario usuario){
        this.usuarioRepositoryImpl.persist(usuario);
    }

    public List<Usuario> buscarTodos(){
        return this.usuarioRepositoryImpl.findAll().list();
    }

    public Usuario buscarPorId(Integer id){
        return this.usuarioRepositoryImpl.findById(id);
    }

    public void actualizarUsuario(Integer id, Usuario usuario){
        Usuario unew = this.buscarPorId(id);

        if(unew != null){
            unew.setNombre(usuario.getNombre());
            unew.setCorreo(usuario.getCorreo());
            unew.setFechaCreacion(usuario.getFechaCreacion());
        }

    }

    public void eliminarPorId(Integer id){
        this.usuarioRepositoryImpl.delete(this.buscarPorId(id));;
    }

}
