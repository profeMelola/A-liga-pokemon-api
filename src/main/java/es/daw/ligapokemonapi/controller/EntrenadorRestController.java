package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.service.EntrenadorService;
import es.daw.ligapokemonapi.service.PokemonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor // inyección por constructor
public class EntrenadorRestController {

    // ----------------------------------
    // inyección por propiedad
//    @Autowired
//    private EntrenadorRepository entrenadorRepository;

    // --------------------------------------
    // inyección por constructor
    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;

    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

//    public EntrenadorRestController(EntrenadorService entrenadorService, EntrenadorMapper entrenadorMapper, PokemonService pokemonService) {
//        this.entrenadorService = entrenadorService;
//        this.entrenadorMapper = entrenadorMapper;
//        this.pokemonService = pokemonService;
//    }
    // -----------------------------


    @GetMapping
    //public ResponseEntity<List<Entrenador>> listar() {
    public ResponseEntity<List<EntrenadorResponse>> listar() {

        //entrenadorService.listar().forEach(entrenador -> {})
        // FORMA 1: IMPERATIVO
//        List<EntrenadorResponse> respuesta = new ArrayList<>();
//
//        for (Entrenador entrenador : entrenadorService.listar()) {
//            respuesta.add(entrenadorMapper.toDto(entrenador));
//        }
//        return ResponseEntity.ok(respuesta);


        // FORMA 2: IMPERATIVO CON LAMBDA
        List<EntrenadorResponse> respuesta = new ArrayList<>();
        entrenadorService.listar().forEach(entrenador -> {
            respuesta.add(entrenadorMapper.toDto(entrenador));
        });
        return ResponseEntity.ok(respuesta);

        // FORMA 3: DECLARITIVO FUNCIONAL
//        return ResponseEntity.ok(entrenadorService.listar().stream()
//                .map(entrenadorMapper::toDto)
//                .toList());

        // KK!!!! NO DEVUELVO DIRECTAMENTE LOS ENTITIES!!!!!
        //return ResponseEntity.ok(entrenadorService.listar());// ← devolvemos la entidad
    }

    // RETO 1: https://github.com/profeMelola/DWES-03-2026-27/blob/main/ejercicios/liga-pokemon-api.md#retos-del-paso-3
    // GET /api/v1/entrenadores/{id}

    // PENDIENTE!!! ES ADECUADO RECIBIR UN OPTIONAL DEL SERVICIO O MEJOR DIRECTAMENTE LA ENTIDAD?
    @GetMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok( entrenadorMapper.toDto(entrenadorService.buscarPorId(id)) );

    }

    // EN OBSERVACIÓN!!! EN EL CASO DE QUE EL SERVICIO DEVUELVA UN OPTIONAL...
//    @GetMapping("/{id}")
//    public ResponseEntity<EntrenadorResponse> findById(@PathVariable("id") Long id) {
//        return entrenadorService.buscarPorId(id)
//                .map(entrenador -> ResponseEntity.ok(entrenadorMapper.toDto(entrenador)))
//                .orElseGet(() -> ResponseEntity.<EntrenadorResponse>notFound().build());
//    }

    // GET /api/v1/entrenadores/{id}/pokemon
    // GET /api/v1/pokemon/entrenador/{id} // maaaaaaaaaaaaaal, no cumple con la semática REST

    // BIEN (subrecurso):  GET /api/v1/entrenadores/{id}/pokemon
    // BIEN (filtro):      GET /api/v1/pokemon?entrenadorId={id}
    // MAL:                GET /api/v1/pokemon/entrenador/{id} -> no sigue las convenciones REST de URIs: 'entrenador' no es un subrecurso de 'pokemon', es un filtro

    @GetMapping("/{id}/pokemon")
    public ResponseEntity<List<PokemonResponse>> listarPokemonPorIdEntrenador(@PathVariable("id") Long idEntrenador) {

        List<PokemonResponse> respuesta = new ArrayList<>();

        pokemonService.listarPorEntrenador(idEntrenador).forEach(pokemon -> {
            respuesta.add(pokemonMapper.toDto(pokemon));
        });

        return ResponseEntity.ok(respuesta);


    }

    // ------- RETOS ------
    @PostMapping
    public ResponseEntity<EntrenadorResponse> create(@Valid @RequestBody EntrenadorRequest request) {

        Entrenador entrenadorCreado = entrenadorService.crear(entrenadorMapper.toEntity(request));

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()   // http://localhost:8080/api/v1/entrenador
                .path("/{id}")                                       // .../{id}
                .buildAndExpand(entrenadorCreado.getId())                   // .../8
                .toUri();

        //return ResponseEntity.created(uri).build(); // no devuelve JSON en el body del response

        return ResponseEntity.created(uri).body(entrenadorMapper.toDto(entrenadorCreado));


    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> update(@PathVariable("id") Long id,
                                                     @Valid @RequestBody EntrenadorRequest request) {

        Entrenador entrenadorActualizado = entrenadorService.actualizar(id,request);

        return ResponseEntity.ok(entrenadorMapper.toDto(entrenadorActualizado));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        entrenadorService.eliminar(id);
        return ResponseEntity.noContent().build(); //204
    }


}