package com.ejemplo.tareas.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TareaRequestDTO {

    /** Título o nombre de la tarea */
    @NotBlank(message = "El título es obligatorio")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    private String titulo;

    /** Descripción detallada de la tarea */
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    /** Estado actual de la tarea (PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA) */
    private String estado;

    /** Nivel de prioridad de la tarea (BAJA, MEDIA, ALTA, URGENTE) */
    private String prioridad;

    /** Fecha límite para completar la tarea */
    private LocalDateTime fechaVencimiento;
}