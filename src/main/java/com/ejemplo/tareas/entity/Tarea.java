package com.ejemplo.tareas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "tareas")
public class Tarea {

    /** Identificador único de la tarea */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Título o nombre de la tarea */
    @NotBlank(message = "El título es obligatorio")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String titulo;

    /** Descripción detallada de la tarea */
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    @Column(length = 500)
    private String descripcion;

    /** Estado actual de la tarea (PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA) */
    @Column(nullable = false)
    private String estado;

    /** Nivel de prioridad de la tarea (BAJA, MEDIA, ALTA, URGENTE) */
    @Column(nullable = false)
    private String prioridad;

    /** Fecha límite para completar la tarea */
    @Column(name = "fecha_vencimiento")
    private LocalDateTime fechaVencimiento;

    /** Indica si la tarea ya fue completada */
    @Column(name = "completada")
    private Boolean completada = false;

    /** Fecha y hora de creación de la tarea */
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    /** Fecha y hora de la última modificación de la tarea */
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    /** Asigna valores por defecto antes de persistir por primera vez */
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaModificacion = LocalDateTime.now();
        if (estado == null) {
            estado = "PENDIENTE";
        }
        if (prioridad == null) {
            prioridad = "MEDIA";
        }
    }

    /** Actualiza la fecha de modificación antes de cada actualización */
    @PreUpdate
    protected void onUpdate() {
        fechaModificacion = LocalDateTime.now();
    }
}