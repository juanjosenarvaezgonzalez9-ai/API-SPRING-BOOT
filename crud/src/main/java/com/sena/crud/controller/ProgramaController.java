package com.sena.crud.controller;

import com.sena.crud.dto.ProgramaRequest;
import com.sena.crud.dto.ProgramaResponse;
import com.sena.crud.service.ProgramaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/programas")
public class ProgramaController {

    private final ProgramaService programaService;

    public ProgramaController(ProgramaService programaService) {
        this.programaService = programaService;
    }

    @GetMapping
    public ResponseEntity<List<ProgramaResponse>> listarTodos() {
        return ResponseEntity.ok(programaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProgramaResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(programaService.obtenerPorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProgramaResponse>> buscar(
            @RequestParam(name = "texto", required = false, defaultValue = "") String texto
    ) {
        return ResponseEntity.ok(programaService.buscar(texto));
    }

    @PostMapping
    public ResponseEntity<ProgramaResponse> crear(@Valid @RequestBody ProgramaRequest request) {
        ProgramaResponse creado = programaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgramaResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProgramaRequest request
    ) {
        return ResponseEntity.ok(programaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
        programaService.eliminar(id);
        return ResponseEntity.ok(Map.of(
                "message", "Programa eliminado correctamente",
                "id", id
        ));
    }
}
