package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

    // PENDIENTE MÉTODOS ESPECÍFICOS!!!
    public List<Pokemon> findByEntrenadorId(Long entrenadorId);

    //  CONSULTAS DERIVADAS...
    boolean existsByEntrenadorId(Long entrenadorId);
}
