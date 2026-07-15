package ec.edu.uce.web.resource;

import ec.edu.uce.application.service.UsuarioService;
import ec.edu.uce.domain.model.Usuario;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/usuarios")
public class UsuarioResource {

    @Inject
    private UsuarioService usuarioService;

    public Usuario buscarPorId(Integer id){
        return this.usuarioService.buscarPorId(id);
    }

}
