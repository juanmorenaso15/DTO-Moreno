package com.ejemplo.tareas.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TareaResponseDTO {

    /** Identificador único de la tarea */
    private Long id;

    /** Título o nombre de la tarea */
    private String titulo;

    /** Descripción detallada de la tarea */
    private String descripcion;

    /** Estado actual de la tarea (PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA) */
    private String estado;

    /** Nivel de prioridad de la tarea (BAJA, MEDIA, ALTA, URGENTE) */
    private String prioridad;

    /** Fecha límite para completar la tarea */
    private LocalDateTime fechaVencimiento;

    /** Indica si la tarea ya fue completada */
    private Boolean completada;

    /** Fecha y hora de creación de la tarea */
    private LocalDateTime fechaCreacion;

    /** Fecha y hora de la última modificación de la tarea */
    private LocalDateTime fechaModificacion;
}