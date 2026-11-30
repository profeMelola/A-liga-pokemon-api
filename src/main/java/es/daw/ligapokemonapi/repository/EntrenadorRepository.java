package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository // no es necesario
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
}
