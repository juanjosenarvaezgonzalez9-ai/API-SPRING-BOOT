package com.sena.crud.dto;

import com.sena.crud.model.Aprendiz;

import java.time.LocalDate;

public record AprendizResponse(
        Long id,
        String documento,
        String nombres,
        String apellidos,
        String correo,
        String telefono,
        LocalDate fechaNacimiento,
        String ciudad,
        String estado
) {
    public static AprendizResponse fromEntity(Aprendiz aprendiz) {
        return new AprendizResponse(
                aprendiz.getId(),
                aprendiz.getDocumento(),
                aprendiz.getNombres(),
                aprendiz.getApellidos(),
                aprendiz.getCorreo(),
                aprendiz.getTelefono(),
                aprendiz.getFechaNacimiento(),
                aprendiz.getCiudad(),
                aprendiz.getEstado()
        );
    }
}
