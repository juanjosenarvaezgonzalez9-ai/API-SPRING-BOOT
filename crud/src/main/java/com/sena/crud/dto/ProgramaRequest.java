package com.sena.crud.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProgramaRequest(
        @NotBlank(message = "El nombre del programa es obligatorio")
        @Size(max = 150, message = "El nombre no puede superar 150 caracteres")
        String nombre,

        @NotBlank(message = "El codigo del programa es obligatorio")
        @Size(max = 50, message = "El codigo no puede superar 50 caracteres")
        String codigo,

        @NotBlank(message = "El nivel es obligatorio")
        @Pattern(regexp = "^(Técnico|Tecnico|Tecnólogo|Tecnologo)$", flags = Pattern.Flag.CASE_INSENSITIVE,
                message = "El nivel debe ser Técnico o Tecnólogo")
        String nivel,

        @NotNull(message = "La duracion en meses es obligatoria")
        @Min(value = 1, message = "La duracion minima es 1 mes")
        @Max(value = 60, message = "La duracion maxima es 60 meses")
        Integer duracion,

        @NotBlank(message = "El estado es obligatorio")
        @Pattern(regexp = "^(activo|inactivo)$", flags = Pattern.Flag.CASE_INSENSITIVE,
                message = "El estado debe ser activo o inactivo")
        String estado
) {
}
