package com.sena.crud.service;

import com.sena.crud.dto.ProgramaRequest;
import com.sena.crud.dto.ProgramaResponse;
import com.sena.crud.exception.BusinessException;
import com.sena.crud.exception.ResourceNotFoundException;
import com.sena.crud.model.Programa;
import com.sena.crud.repository.ProgramaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProgramaService {

    private final ProgramaRepository programaRepository;

    public ProgramaService(ProgramaRepository programaRepository) {
        this.programaRepository = programaRepository;
    }

    public List<ProgramaResponse> listarTodos() {
        List<Programa> programas = programaRepository.findAll(Sort.by("id"));
        List<ProgramaResponse> respuesta = new ArrayList<>();
        for (Programa p : programas) {
            respuesta.add(ProgramaResponse.fromEntity(p));
        }
        return respuesta;
    }

    public ProgramaResponse obtenerPorId(Long id) {
        Programa programa = programaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un programa con id " + id));
        return ProgramaResponse.fromEntity(programa);
    }

    public List<ProgramaResponse> buscar(String texto) {
        if (texto == null || texto.isBlank()) {
            return listarTodos();
        }
        List<Programa> encontrados = programaRepository.buscarPorTexto(texto.trim());
        List<ProgramaResponse> respuesta = new ArrayList<>();
        for (Programa p : encontrados) {
            respuesta.add(ProgramaResponse.fromEntity(p));
        }
        return respuesta;
    }

    public ProgramaResponse crear(ProgramaRequest req) {
        String codigo = req.codigo().trim();
        if (programaRepository.findByCodigoIgnoreCase(codigo).isPresent()) {
            throw new BusinessException("Ya existe un programa con el codigo " + codigo);
        }

        Programa nuevo = new Programa();
        nuevo.setNombre(req.nombre().trim());
        nuevo.setCodigo(codigo);
        nuevo.setNivel(req.nivel().trim());
        nuevo.setDuracion(req.duracion());
        nuevo.setEstado(req.estado().trim().toLowerCase());

        Programa guardado = programaRepository.save(nuevo);
        return ProgramaResponse.fromEntity(guardado);
    }

    public ProgramaResponse actualizar(Long id, ProgramaRequest req) {
        Programa programa = programaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un programa con id " + id));

        String codigo = req.codigo().trim();
        Optional<Programa> existente = programaRepository.findByCodigoIgnoreCase(codigo);
        if (existente.isPresent() && !existente.get().getId().equals(id)) {
            throw new BusinessException("Ya existe otro programa con el codigo " + codigo);
        }

        programa.setNombre(req.nombre().trim());
        programa.setCodigo(codigo);
        programa.setNivel(req.nivel().trim());
        programa.setDuracion(req.duracion());
        programa.setEstado(req.estado().trim().toLowerCase());

        return ProgramaResponse.fromEntity(programaRepository.save(programa));
    }

    public void eliminar(Long id) {
        if (!programaRepository.existsById(id)) {
            throw new ResourceNotFoundException("No existe un programa con id " + id);
        }
        programaRepository.deleteById(id);
    }
}
