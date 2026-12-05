package com.sena.crud.service;

import com.sena.crud.dto.AprendizRequest;
import com.sena.crud.dto.AprendizResponse;
import com.sena.crud.exception.BusinessException;
import com.sena.crud.exception.ResourceNotFoundException;
import com.sena.crud.model.Aprendiz;
import com.sena.crud.repository.AprendizRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AprendizService {

    private final AprendizRepository aprendizRepository;

    public AprendizService(AprendizRepository aprendizRepository) {
        this.aprendizRepository = aprendizRepository;
    }

    public List<AprendizResponse> listarTodos() {
        List<Aprendiz> lista = aprendizRepository.findAll(Sort.by("id"));
        List<AprendizResponse> respuesta = new ArrayList<>();
        for (Aprendiz a : lista) {
            respuesta.add(AprendizResponse.fromEntity(a));
        }
        return respuesta;
    }

    public AprendizResponse obtenerPorId(Long id) {
        Aprendiz aprendiz = aprendizRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un aprendiz con id " + id));
        return AprendizResponse.fromEntity(aprendiz);
    }

    public List<AprendizResponse> buscar(String texto) {
        if (texto == null || texto.isBlank()) {
            return listarTodos();
        }
        List<Aprendiz> encontrados = aprendizRepository.buscarPorNombreApellidoODocumento(texto.trim());
        List<AprendizResponse> respuesta = new ArrayList<>();
        for (Aprendiz a : encontrados) {
            respuesta.add(AprendizResponse.fromEntity(a));
        }
        return respuesta;
    }

    public AprendizResponse crear(AprendizRequest req) {
        String documento = req.documento().trim();
        String correo = req.correo().trim().toLowerCase();

        if (aprendizRepository.findByDocumento(documento).isPresent()) {
            throw new BusinessException("Ya existe un aprendiz con el documento " + documento);
        }
        if (aprendizRepository.findByCorreoIgnoreCase(correo).isPresent()) {
            throw new BusinessException("Ya existe un aprendiz con el correo " + correo);
        }

        Aprendiz nuevo = new Aprendiz();
        nuevo.setDocumento(documento);
        nuevo.setNombres(req.nombres().trim());
        nuevo.setApellidos(req.apellidos().trim());
        nuevo.setCorreo(correo);
        nuevo.setTelefono(req.telefono().trim());
        nuevo.setFechaNacimiento(req.fechaNacimiento());
        nuevo.setCiudad(req.ciudad().trim());
        nuevo.setEstado(req.estado().trim().toLowerCase());

        return AprendizResponse.fromEntity(aprendizRepository.save(nuevo));
    }

    public AprendizResponse actualizar(Long id, AprendizRequest req) {
        Aprendiz aprendiz = aprendizRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un aprendiz con id " + id));

        String documento = req.documento().trim();
        String correo = req.correo().trim().toLowerCase();

        Optional<Aprendiz> porDoc = aprendizRepository.findByDocumento(documento);
        if (porDoc.isPresent() && !porDoc.get().getId().equals(id)) {
            throw new BusinessException("Ya existe otro aprendiz con el documento " + documento);
        }

        Optional<Aprendiz> porCorreo = aprendizRepository.findByCorreoIgnoreCase(correo);
        if (porCorreo.isPresent() && !porCorreo.get().getId().equals(id)) {
            throw new BusinessException("Ya existe otro aprendiz con el correo " + correo);
        }

        aprendiz.setDocumento(documento);
        aprendiz.setNombres(req.nombres().trim());
        aprendiz.setApellidos(req.apellidos().trim());
        aprendiz.setCorreo(correo);
        aprendiz.setTelefono(req.telefono().trim());
        aprendiz.setFechaNacimiento(req.fechaNacimiento());
        aprendiz.setCiudad(req.ciudad().trim());
        aprendiz.setEstado(req.estado().trim().toLowerCase());

        return AprendizResponse.fromEntity(aprendizRepository.save(aprendiz));
    }

    public void eliminar(Long id) {
        if (!aprendizRepository.existsById(id)) {
            throw new ResourceNotFoundException("No existe un aprendiz con id " + id);
        }
        aprendizRepository.deleteById(id);
    }
}
