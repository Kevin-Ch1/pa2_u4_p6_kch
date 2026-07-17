package ec.edu.uce.web.resource;

import java.util.List;

import ec.edu.uce.application.service.UsuarioService;
import ec.edu.uce.domain.model.Usuario;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/usuarios")
public class UsuarioResource {

    @Inject
    private UsuarioService usuarioService;

    @Path("/todos")
    @GET
    public List<Usuario> buscarTodos(){
        return this.usuarioService.buscarTodos();
    }

    @Path("/porId/{id}")
    @GET
    public Usuario buscarPorId(@PathParam("id") Integer id){
        return this.usuarioService.buscarPorId(id);
    }

    @Path("/guardar")
    @POST
    public void guardar(Usuario usuario){
        this.usuarioService.guardaUsuario(usuario);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Integer id, Usuario usuario){
        this.usuarioService.actualizarUsuario(id, usuario);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(Integer id){
        this.usuarioService.eliminarPorId(id);
    }


}
