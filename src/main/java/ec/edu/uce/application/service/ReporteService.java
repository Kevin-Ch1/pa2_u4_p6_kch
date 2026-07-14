package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infrastructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    
    public List<Reporte> buscarTodos(){
        return this.reporteRepositoryImpl.findAll().list();
    }

    public Reporte buscarPorId(Integer id){
        return this.reporteRepositoryImpl.findById(id);
    }

    public void guardarReporte(Reporte reporte){
        this.reporteRepositoryImpl.persist(reporte);
    }

    public void eliminarPorId(Integer id){
        this.reporteRepositoryImpl.delete(this.buscarPorId(id));
    }

    public void actualizarReporte(Integer id, Reporte reporte){
        Reporte repoBase = this.reporteRepositoryImpl.findById(id);

        if(repoBase != null){
            repoBase.setTitulo(reporte.getTitulo());
            repoBase.setTipoReporte(reporte.getTipoReporte());
            repoBase.setCodigoReferencia(reporte.getCodigoReferencia());
            repoBase.setDescripcion(reporte.getDescripcion());
            repoBase.setFechaCreacion(reporte.getFechaCreacion());
        }
        // No hace falta explicitamente un update
    }

}
