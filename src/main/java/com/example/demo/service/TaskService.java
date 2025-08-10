package com.example.demo.service;

import com.example.demo.model.Status;
import com.example.demo.model.Task;
import com.example.demo.repository.TasksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TasksRepository tasksRepository;

    public List<Task> mostrarTareas(){
        return tasksRepository.findAll();
    }

    public List<Task> mostrarTareaPorStatus(Status status){
        return tasksRepository.findByStatus(status);
    }

    public Optional<Task> buscarPorId(Long id){
        return tasksRepository.findById(id);
    }

    public Task crearTarea(Task nuevaTarea){
        return tasksRepository.save(nuevaTarea);
    }

    public Task actualizarTarea(Long id,Task newTask){
        Optional<Task> optional = tasksRepository.findById(id);
        if (optional.isPresent()){
            Task tareaActualizada = optional.get();
            tareaActualizada.setTitulo(newTask.getTitulo());
            tareaActualizada.setDescripcion(newTask.getDescripcion());
            tareaActualizada.setStatus(newTask.getStatus());
            return tasksRepository.save(tareaActualizada);
        } else {
            return null;
        }
    }

    public void eliminarTarea(Long id){
        tasksRepository.deleteById(id);
    }

}
