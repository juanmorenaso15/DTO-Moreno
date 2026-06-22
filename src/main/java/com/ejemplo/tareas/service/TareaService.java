package com.ejemplo.tareas.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ejemplo.tareas.dto.TareaRequestDTO;
import com.ejemplo.tareas.dto.TareaResponseDTO;
import com.ejemplo.tareas.entity.Tarea;
import com.ejemplo.tareas.exception.ResourceNotFoundException;
import com.ejemplo.tareas.repository.TareaRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TareaService {

    /** Repositorio para operaciones con tareas */
    private final TareaRepository tareaRepository;

    /**
     * Constructor del servicio de tareas
     * 
     * @param tareaRepository Repositorio de tareas inyectado por Spring
     */
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    /**
     * Crea una nueva tarea
     * 
     * @param requestDTO DTO con los datos de la tarea a crear
     * @return DTO con los datos de la tarea creada
     */
    @Transactional
    public TareaResponseDTO crearTarea(TareaRequestDTO requestDTO) {
        Tarea tarea = new Tarea();
        tarea.setTitulo(requestDTO.getTitulo());
        tarea.setDescripcion(requestDTO.getDescripcion());
        tarea.setEstado(requestDTO.getEstado());
        tarea.setPrioridad(requestDTO.getPrioridad());
        tarea.setFechaVencimiento(requestDTO.getFechaVencimiento());
        tarea.setCompletada(false);

        Tarea tareaGuardada = tareaRepository.save(tarea);
        return convertirADTO(tareaGuardada);
    }

    /**
     * Lista todas las tareas registradas
     * 
     * @return Lista de DTOs con los datos de todas las tareas
     */
    @Transactional(readOnly = true)
    public List<TareaResponseDTO> listarTareas() {
        return tareaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    /**
     * Edita una tarea existente
     * 
     * @param id         ID de la tarea a editar
     * @param requestDTO DTO con los nuevos datos de la tarea
     * @return DTO con los datos de la tarea actualizada
     * @throws ResourceNotFoundException Si la tarea no existe
     */
    @Transactional
    public TareaResponseDTO editarTarea(Long id, TareaRequestDTO requestDTO) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con ID: " + id));

        tarea.setTitulo(requestDTO.getTitulo());
        tarea.setDescripcion(requestDTO.getDescripcion());
        tarea.setEstado(requestDTO.getEstado());
        tarea.setPrioridad(requestDTO.getPrioridad());
        tarea.setFechaVencimiento(requestDTO.getFechaVencimiento());

        Tarea tareaActualizada = tareaRepository.save(tarea);
        return convertirADTO(tareaActualizada);
    }

    /**
     * Elimina una tarea por su ID
     * 
     * @param id ID de la tarea a eliminar
     * @throws ResourceNotFoundException Si la tarea no existe
     */
    @Transactional
    public void eliminarTarea(Long id) {
        if (!tareaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tarea no encontrada con ID: " + id);
        }
        tareaRepository.deleteById(id);
    }

    /**
     * Convierte una entidad Tarea a su DTO de respuesta
     * 
     * @param tarea Entidad Tarea a convertir
     * @return DTO con los datos de la tarea
     */
    private TareaResponseDTO convertirADTO(Tarea tarea) {
        TareaResponseDTO dto = new TareaResponseDTO();
        dto.setId(tarea.getId());
        dto.setTitulo(tarea.getTitulo());
        dto.setDescripcion(tarea.getDescripcion());
        dto.setEstado(tarea.getEstado());
        dto.setPrioridad(tarea.getPrioridad());
        dto.setFechaVencimiento(tarea.getFechaVencimiento());
        dto.setCompletada(tarea.getCompletada());
        dto.setFechaCreacion(tarea.getFechaCreacion());
        dto.setFechaModificacion(tarea.getFechaModificacion());
        return dto;
    }
}