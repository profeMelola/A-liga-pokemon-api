package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }

    public List<Pokemon> listarPorEntrenador(Long entrenadorId){
        // REGLAS DE NEGOCIO Y VALIDACIONES
        // 1. Comprobar que el id del entrenador existe
        if(!entrenadorRepository.existsById(entrenadorId)){
            throw new RecursoNoEncontradoException("No existe el Entrenador con id " + entrenadorId);
        }

        // 2. Obtener del repositorio los datos (la lista de pokemon filtrado por id de entrenador)
        return pokemonRepository.findByEntrenadorId(entrenadorId);

    }


    // -------
    // INSERT
    public Pokemon capturar(Pokemon pokemon, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId));

        pokemon.setFechaCaptura(LocalDate.now());

        entrenador.addPokemon(pokemon);              // helper del paso 2.5

//        entrenador.getPokemon().add(pokemon);           // El insert falla porque entrenador_id es NOT NULL.


        return pokemonRepository.save(pokemon);
    }

    // UPDATE
    public Pokemon entrenar(Long id, String apodo, Integer nivel) {
        Pokemon pokemon = buscarPorId(id);           // 404 si no existe (paso 5)
        pokemon.setApodo(apodo);
        pokemon.setNivel(nivel);
        return pokemonRepository.save(pokemon);
    }

    // DELETE
    public void liberar(Long id) {
        Pokemon pokemon = buscarPorId(id);           // 404 si no existe (paso 5)
        pokemonRepository.delete(pokemon);

        //pokemonRepository.deleteById(id); // si no existe el id, no da error...
    }

}

