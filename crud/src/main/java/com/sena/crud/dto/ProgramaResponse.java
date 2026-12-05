package com.sena.crud.dto;

import com.sena.crud.model.Programa;

public record ProgramaResponse(
        Long id,
        String nombre,
        String codigo,
        String nivel,
        Integer duracion,
        String estado
) {
    public static ProgramaResponse fromEntity(Programa programa) {
        return new ProgramaResponse(
                programa.getId(),
                programa.getNombre(),
                programa.getCodigo(),
                programa.getNivel(),
                programa.getDuracion(),
                programa.getEstado()
        );
    }
}
