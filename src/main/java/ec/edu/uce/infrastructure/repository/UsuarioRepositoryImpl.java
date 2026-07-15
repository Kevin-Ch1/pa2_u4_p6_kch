package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Usuario;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class UsuarioRepositoryImpl implements PanacheRepositoryBase<Usuario, Integer> {

}
