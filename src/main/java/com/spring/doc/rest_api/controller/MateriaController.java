package com.spring.doc.rest_api.controller;

import com.spring.doc.rest_api.dto.materia.MateriaRequestDTO;
import com.spring.doc.rest_api.dto.materia.MateriaResponseDTO;
import com.spring.doc.rest_api.service.MateriaService;
import jakarta.annotation.Nullable;
import jakarta.websocket.server.PathParam;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/materias")
public class MateriaController {

    private final MateriaService materiaService;

    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    @GetMapping()
    public ResponseEntity<Page<MateriaResponseDTO>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam("search") @Nullable String search
    ){
        return ResponseEntity.ok(materiaService.listAll(page, size, search));
    }

    @PostMapping
    public ResponseEntity<MateriaResponseDTO> save(@RequestBody MateriaRequestDTO materiaRequestDTO){
        MateriaResponseDTO response = materiaService.create(materiaRequestDTO);
        URI location = URI.create("/materia/" + response.id());
        return ResponseEntity.created(location).body(response);
    }

}
