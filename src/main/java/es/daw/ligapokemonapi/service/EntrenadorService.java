package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.exception.ConflictoException;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;
    private final PokemonRepository pokemonRepository;

    public List<Entrenador> listar() {
        return entrenadorRepository.findAll();
    }

//    public Optional<Entrenador> buscarPorId(Long id) {
//        return Optional.of(entrenadorRepository.findById(id)
//                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id "+id)
//                ));
//
//    }

    public Entrenador buscarPorId(Long id) {

        // ----------- TRASTEANDO CON OPTIONAL -------------------
//        Optional<Entrenador> entrenadorOpt = entrenadorRepository.findById(id);
//        Entrenador entrenador = entrenadorOpt.get();
//
//        Optional<String> entrenadorString = entrenadorOpt.map(Entrenador::toString);
//        String cadena = entrenadorOpt.map(Entrenador::toString).get();
//
//        String nombreEntrenador = entrenadorOpt.map(Entrenador::getNombre).get();
//
//        if (entrenadorOpt.isPresent()) {
//
//        }
//        if (entrenadorOpt.isEmpty()){}
        // ------------------------------------------


        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id "+id)
                );
    }

    public Entrenador crear(Entrenador entrenador) {

        // PENDIENTE!!!!
        // Regla de negocio: verificar si existe en BD un entrenador con ese nombre
        // Uso de excepción propia ConflictoException: Ya existe un entrenador con el nombre XXX
        // if() .....


        return entrenadorRepository.save(entrenador);  // como no lleva id, hace un insert
    }

    public Entrenador actualizar(Long id, EntrenadorRequest request) {
        Entrenador entrenador = buscarPorId(id);
        entrenador.setNombre(request.nombre().trim());
        entrenador.setCiudad(request.ciudad().trim());

        return entrenadorRepository.save(entrenador);



    }

    public void eliminar(Long id) {
        Entrenador entrenador = buscarPorId(id);

        // Regla de negocio: si el entrenador tiene pokemon capturador, propagar excepción ConflictoException
        if (pokemonRepository.existsByEntrenadorId(id)){
            throw new ConflictoException("No se puede borrar a "+entrenador.getNombre()+": todavía tiene Pokemon. Libéralos o intercámbiales antes.");
        }

        entrenadorRepository.delete(entrenador);
    }



}