package com.example.demo.controller;

import com.example.demo.model.Status;
import com.example.demo.model.Task;
import com.example.demo.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tareas")
@CrossOrigin("*")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> mostrarProductos(){
        return taskService.mostrarTareas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> buscarPorId(@PathVariable Long id){
       Optional<Task> optional = taskService.buscarPorId(id);
       return optional.map(ResponseEntity::ok)
               .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/filtrar/status/{status}")
    public List<Task> filtrarStatus(@PathVariable Status status){
        return taskService.mostrarTareaPorStatus(status);
    }

    @PostMapping
    public ResponseEntity<Task> agregarTarea(@RequestBody Task tarea){
        if(tarea.getTitulo() != null && tarea.getDescripcion() != null && tarea.getStatus() != null){
            Task creada = this.taskService.crearTarea(tarea);
            return ResponseEntity.status(HttpStatus.CREATED).body(creada);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> actualizarTarea(@PathVariable Long id, @RequestBody Task task){
        Task tarea = this.taskService.actualizarTarea(id, task);
        return tarea != null ? ResponseEntity.ok(tarea) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id){
        taskService.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }

}
