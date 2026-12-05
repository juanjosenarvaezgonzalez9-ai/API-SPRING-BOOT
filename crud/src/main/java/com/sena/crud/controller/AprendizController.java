package com.sena.crud.controller;

import com.sena.crud.dto.AprendizRequest;
import com.sena.crud.dto.AprendizResponse;
import com.sena.crud.service.AprendizService;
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
@RequestMapping("/api/aprendices")
public class AprendizController {

    private final AprendizService aprendizService;

    public AprendizController(AprendizService aprendizService) {
        this.aprendizService = aprendizService;
    }

    @GetMapping
    public ResponseEntity<List<AprendizResponse>> listarTodos() {
        return ResponseEntity.ok(aprendizService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AprendizResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(aprendizService.obtenerPorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<AprendizResponse>> buscar(
            @RequestParam(name = "texto", required = false, defaultValue = "") String texto
    ) {
        return ResponseEntity.ok(aprendizService.buscar(texto));
    }

    @PostMapping
    public ResponseEntity<AprendizResponse> crear(@Valid @RequestBody AprendizRequest request) {
        AprendizResponse creado = aprendizService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AprendizResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody AprendizRequest request
    ) {
        return ResponseEntity.ok(aprendizService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
        aprendizService.eliminar(id);
        return ResponseEntity.ok(Map.of(
                "message", "Aprendiz eliminado correctamente",
                "id", id
        ));
    }
}
