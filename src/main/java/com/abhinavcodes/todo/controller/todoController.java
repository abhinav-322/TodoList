package com.abhinavcodes.todo.controller;

import com.abhinavcodes.todo.entity.todoTask;
import com.abhinavcodes.todo.services.TodoListServices;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class todoController {
    @Autowired
    private TodoListServices service;

    @GetMapping("/")
    public String home(){
        return "TODO APP";
    }

    @PostMapping("/addtodo")
    public Boolean addTodos(@RequestBody todoTask task){
        service.saveTask(task);
        return true;
    }

    @GetMapping("/alltodos")
    public List<todoTask> alltodos(){
        return service.getAllTasks();
    }

    @DeleteMapping("/deletetask/{id}")
    public List<todoTask> deleteTask(@PathVariable ObjectId id){
        return service.deleteTaskById(id);
    }

    @PutMapping("updatetask/{id}")
    public List<todoTask> updateTask(@RequestBody todoTask t, @PathVariable ObjectId id){
        return service.updateOneTask(t,id);
    }

    @GetMapping("/gettaskbyid/{id}")
    public Optional<todoTask> getTaskById(@PathVariable ObjectId id){
        return service.getOneTaskById(id);
    }

    @DeleteMapping("/deleteall")
    public Boolean deletetodo(){
        return service.deleteAll();
    }
}
