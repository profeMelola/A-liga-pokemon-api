package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//@Repository // no es necesario
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {

    //List<Entrenador> findByCiudadAndNombre(String , String );

    // PENDIENTE!!!! USAR CONSULTA DERIVADA PARA BUSCAR UN ENTRENADOR POR NOMBRE...

    // public abstract... TOOOOODOS. No lo pongo
    //boolean existsByXXXXXX
}
