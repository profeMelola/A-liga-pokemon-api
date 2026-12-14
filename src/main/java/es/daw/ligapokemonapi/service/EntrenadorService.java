package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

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

}