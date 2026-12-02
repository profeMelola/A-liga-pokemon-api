package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.service.EntrenadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;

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


        // FORMA 2: DECLARATIVA O PROGRAMACIÓN FUNCIONAL
        List<EntrenadorResponse> respuesta = new ArrayList<>();
        entrenadorService.listar().forEach(entrenador -> {
            respuesta.add(entrenadorMapper.toDto(entrenador));
        });
        return ResponseEntity.ok(respuesta);

        // KK!!!! NO DEVUELVO DIRECTAMENTE LOS ENTITIES!!!!!
        //return ResponseEntity.ok(entrenadorService.listar());// ← devolvemos la entidad
    }
}