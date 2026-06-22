package com.ejemplo.tareas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ejemplo.tareas.entity.Tarea;

import java.time.LocalDateTime;
import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

    /**
     * Busca tareas por estado
     * 
     * @param estado Estado de la tarea (PENDIENTE, EN_PROGRESO, COMPLETADA,
     *               CANCELADA)
     * @return Lista de tareas con el estado especificado
     */
    List<Tarea> findByEstado(String estado);

    /**
     * Busca tareas por estado de completado
     * 
     * @param completada true para tareas completadas, false para pendientes
     * @return Lista de tareas con el estado de completado especificado
     */
    List<Tarea> findByCompletada(Boolean completada);

    /**
     * Busca tareas por prioridad
     * 
     * @param prioridad Nivel de prioridad (BAJA, MEDIA, ALTA, URGENTE)
     * @return Lista de tareas con la prioridad especificada
     */
    List<Tarea> findByPrioridad(String prioridad);

    /**
     * Busca tareas con fecha de vencimiento anterior a la fecha especificada
     * 
     * @param fecha Fecha límite
     * @return Lista de tareas vencidas
     */
    List<Tarea> findByFechaVencimientoBefore(LocalDateTime fecha);

    /**
     * Busca tareas cuyo título contenga el texto especificado (ignorando
     * mayúsculas/minúsculas)
     * 
     * @param titulo Texto a buscar en el título
     * @return Lista de tareas que coinciden con la búsqueda
     */
    List<Tarea> findByTituloContainingIgnoreCase(String titulo);
}