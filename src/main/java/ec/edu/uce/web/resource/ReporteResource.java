package ec.edu.uce.web.resource;

import java.util.List;

import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

// Al ser una aplicacion web
// Es necesario darle una ruta para acceder a los reportes
@Path("/reportes")
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    // Desde el navegador solo se puede ejecutar GET

    // http://localhost:8080/reportes/porId
    // Con @PathParam("[nombre]") se envia los parametros
    // Esta asociado con el @Path("/porId/{[nombre]}") 
    @Path("/porId/{id}")
    @GET
    public Reporte buscarPorId(@PathParam("id") Integer id){
        return this.reporteService.buscarPorId(id);
    }

    // http://localhost:8080/reportes/todos
    @Path("/todos")
    @GET
    public List<Reporte> buscarTodos(){
        return this.reporteService.buscarTodos();
    }


    @Path("/guardar")
    @POST
    public void guardar(Reporte reporte){
        this.reporteService.guardarReporte(reporte);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Reporte reporte,@PathParam("id") Integer id){
        this.reporteService.actualizarReporte(id, reporte);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id){
        this.reporteService.eliminarPorId(id);
    }

}
