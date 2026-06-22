package com.ejemplo.tareas.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ejemplo.tareas.dto.TareaRequestDTO;
import com.ejemplo.tareas.dto.TareaResponseDTO;
import com.ejemplo.tareas.service.TareaService;

import java.util.List;


@RestController
@RequestMapping("/tareas")
public class TareaController {

    /** */
    private final TareaService tareaService;

    /**
     * 
     * @param tareaService
     */
    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    /**
     * 
     * @param requestDTO
     * @return
     */
    @PostMapping
    public ResponseEntity<TareaResponseDTO> crear(@Valid @RequestBody TareaRequestDTO requestDTO) {
        return new ResponseEntity<>(tareaService.crearTarea(requestDTO), HttpStatus.CREATED);
    }

    /**
     * 
     * @return
     */
    @GetMapping
    public ResponseEntity<List<TareaResponseDTO>> listar() {
        return new ResponseEntity<>(tareaService.listarTareas(), HttpStatus.OK);
    }

    /**
     * 
     * @param id
     * @param requestDTO
     * @return
     */
    @PutMapping("/{id}")
    public ResponseEntity<TareaResponseDTO> editar(
            @PathVariable Long id,
            @Valid @RequestBody TareaRequestDTO requestDTO) {
        return new ResponseEntity<>(tareaService.editarTarea(id, requestDTO), HttpStatus.OK);
    }

    /**
     * 
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tareaService.eliminarTarea(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}