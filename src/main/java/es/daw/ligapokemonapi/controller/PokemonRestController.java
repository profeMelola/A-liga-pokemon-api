package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.PokemonRequest;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.dto.PokemonUpdateRequest;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.service.PokemonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonRestController {

    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<PokemonResponse>> listar() {
        List<PokemonResponse> respuesta = new ArrayList<>();

//        for (Pokemon pokemon : pokemonService.listar()) {
//            respuesta.add(pokemonMapper.toDto(pokemon));
//        }

        pokemonService.listar().forEach(pokemon -> {
            respuesta.add(pokemonMapper.toDto(pokemon));
        });

        return ResponseEntity.ok(respuesta);
    }

    // /api/v1/pokemon/{id}
    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> buscar(@PathVariable("id") Long id) {
        return ResponseEntity.ok(pokemonMapper.toDto(pokemonService.buscarPorId(id)));
    }

    // ------ Retos paso 3. Punto 2. Semántica mal pero funciona....
    // GET /api/v1/pokemon/entrenador/{id}
//    @GetMapping("/entrenador/{id}")
//    public ResponseEntity<List<PokemonResponse>> listarEntrenadorPorId(@PathVariable("id") Long id) {
//        List<Pokemon> entidadesPokemon = pokemonService.listarPorEntrenador(id);
//        List<PokemonResponse> respuesta = new ArrayList<>();
//
//        entidadesPokemon.forEach(pokemon -> {
//            respuesta.add(pokemonMapper.toDto(pokemon));
//        });
//
//        return ResponseEntity.ok(respuesta);
//
//    }

    // INSERT DE POKEMON
    @PostMapping
    public ResponseEntity<PokemonResponse> capturar(@Valid @RequestBody PokemonRequest pokemonRequest) {
        // 1. Convertir el DTO PokemonRequest en Entity Pokemon
        Pokemon pokemon = pokemonMapper.toEntity(pokemonRequest);

        // 2. Capturar y me devuelve el objeto capturado
        Pokemon capturado = pokemonService.capturar(pokemon,pokemonRequest.entrenadorId());

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()   // http://localhost:8080/api/v1/pokemon
                .path("/{id}")                                       // .../pokemon/{id}
                .buildAndExpand(capturado.getId())                   // .../pokemon/8
                .toUri();

        // 3. PENDIENTE EXPLICAR URI!!!!
        //return ResponseEntity.ok(pokemonMapper.toDto(capturado)); // mal porque devuelve un 200


        // 201, con Location
        return ResponseEntity.created(uri).body(pokemonMapper.toDto(capturado));

        // 201, Sin Location
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(pokemonMapper.toDto(capturado));
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<PokemonResponse> entrenar(@PathVariable Long id,
                                                    @Valid @RequestBody PokemonUpdateRequest request) {
        Pokemon entrenado = pokemonService.entrenar(id, request.apodo(), request.nivel());
        return ResponseEntity.ok(pokemonMapper.toDto(entrenado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> liberar(@PathVariable Long id) {
        pokemonService.liberar(id);
        return ResponseEntity.noContent().build(); //204
    }


}